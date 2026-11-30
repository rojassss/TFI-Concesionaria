package disenio.excepciones;

/** Se lanza cuando se intenta agregar un vehículo con un id que ya existe. */
public class VehiculoDuplicadoException extends Exception {
    public VehiculoDuplicadoException(String mensaje) {
        super(mensaje);
    }
}