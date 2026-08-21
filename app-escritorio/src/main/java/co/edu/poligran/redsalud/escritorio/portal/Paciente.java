package co.edu.poligran.redsalud.escritorio.portal;

/** Paciente del catálogo maestro de la red. Los datos son sintéticos. */
public record Paciente(String documento, String nombre, int edad, String sedeHabitual,
                       boolean consentimientoVigente) {

    @Override
    public String toString() {
        return nombre + "  ·  doc. " + documento;
    }
}
