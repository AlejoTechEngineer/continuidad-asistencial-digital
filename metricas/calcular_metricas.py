"""
Calcula el par de métricas acopladas del piloto de continuidad asistencial.

  - Flujo/valor    : lead time mediano de ítem (días).
  - Calidad/defecto: porcentaje de ejecuciones verdes por cambio.

La salida es deliberadamente conjunta: el script no permite reportar una
métrica sin la otra, para evitar el antipatrón de optimización local.

Uso:
    python calcular_metricas.py datos/flujo_piloto.csv
"""

from __future__ import annotations

import sys
from pathlib import Path

import pandas as pd

UMBRAL_VERDES = 85.0  # Función de aptitud definida en ADR-002.

COLUMNAS = ["id", "clase_servicio", "ingreso", "liberacion", "ejecuciones", "ejecuciones_verdes"]


def cargar(ruta: Path) -> pd.DataFrame:
    datos = pd.read_csv(ruta, parse_dates=["ingreso", "liberacion"])
    faltantes = [c for c in COLUMNAS if c not in datos.columns]
    if faltantes:
        raise ValueError(f"Faltan columnas obligatorias en el CSV: {faltantes}")
    return datos


def lead_time_dias(datos: pd.DataFrame) -> pd.Series:
    return (datos["liberacion"] - datos["ingreso"]).dt.total_seconds() / 86400


def porcentaje_verdes(datos: pd.DataFrame) -> float:
    total = datos["ejecuciones"].sum()
    if total == 0:
        return 0.0
    return round(100 * datos["ejecuciones_verdes"].sum() / total, 1)


def interpretar(lead_actual: float, lead_previo: float, verdes: float) -> str:
    """Aplica el protocolo de lectura conjunta documentado en docs/metricas/."""
    flujo_mejora = lead_actual <= lead_previo
    calidad_ok = verdes >= UMBRAL_VERDES

    if flujo_mejora and calidad_ok:
        return "El flujo mejora sin sacrificar calidad. Sostener las políticas vigentes."
    if flujo_mejora and not calidad_ok:
        return ("ALERTA: se acelera degradando la verificación. "
                "Activar la clase de servicio 'conformidad' y revisar ADR-002.")
    if not flujo_mejora and calidad_ok:
        return ("Verificación más exigente aún no absorbida por el flujo. "
                "Revisar límites de trabajo en curso; puede ser transitorio.")
    return "Deterioro en ambos ejes. Reabrir ADR-001 en el punto de reevaluación."


def main(argv: list[str]) -> int:
    if len(argv) != 2:
        print(__doc__)
        return 1

    ruta = Path(argv[1])
    if not ruta.exists():
        print(f"No se encontró el archivo: {ruta}")
        return 1

    datos = cargar(ruta)
    datos = datos.dropna(subset=["liberacion"]).copy()
    datos["lead_time"] = lead_time_dias(datos)
    datos["semana"] = datos["liberacion"].dt.isocalendar().week

    por_semana = datos.groupby("semana").agg(
        lead_time_mediano=("lead_time", "median"),
        items=("id", "count"),
    )
    verdes = porcentaje_verdes(datos)

    semanas = list(por_semana.index)
    lead_actual = float(por_semana.loc[semanas[-1], "lead_time_mediano"])
    lead_previo = float(por_semana.loc[semanas[0], "lead_time_mediano"])

    print("=" * 68)
    print("PAR DE MÉTRICAS ACOPLADAS — piloto de continuidad asistencial")
    print("=" * 68)
    print("\n[Flujo / valor] Lead time mediano por semana (días)")
    print(por_semana.round(2).to_string())

    print("\n[Flujo / valor] Lead time mediano por clase de servicio (días)")
    print(datos.groupby("clase_servicio")["lead_time"].median().round(2).to_string())

    estado = "CUMPLE" if verdes >= UMBRAL_VERDES else "NO CUMPLE"
    print(f"\n[Calidad / defecto] Ejecuciones verdes por cambio: {verdes} %"
          f"  (umbral {UMBRAL_VERDES} % — {estado})")

    print("\n[Lectura conjunta]")
    print(" ", interpretar(lead_actual, lead_previo, verdes))
    print()
    return 0 if verdes >= UMBRAL_VERDES else 2


if __name__ == "__main__":
    raise SystemExit(main(sys.argv))
