package disenio.enums;

// Tipos de vehículos disponibles en la concesionaria y su texto descriptivo.
public enum TipoVehiculo {
    AUTOMOVIL ("Automovil"),
    CAMIONETA ("Camioneta"),
    MOTOCICLETA ("Motocicleta");

    private final String descripcion;

    TipoVehiculo(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }
}

