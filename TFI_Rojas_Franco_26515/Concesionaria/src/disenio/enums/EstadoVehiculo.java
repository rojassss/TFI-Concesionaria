package disenio.enums;

// Estado del vehículo (0 km o usado) con su etiqueta legible.
public enum EstadoVehiculo {
    NUEVO("Nuevo(0Km)"),
    USADO("Usado");

    private final String descripcion;

    EstadoVehiculo(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }
}