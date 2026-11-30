package disenio.excepciones;

/** Se lanza cuando se busca un vehículo que no existe en el stock. */
public class VehiculoNoEncontradoException extends Exception {
    public VehiculoNoEncontradoException(String mensaje) {
        super(mensaje);
    }
}