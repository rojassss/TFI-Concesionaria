package disenio.excepciones;

/** Se lanza cuando los datos ingresados no cumplen las reglas del dominio. */
public class DatosInvalidosException extends Exception {
    public DatosInvalidosException(String mensaje) {
        super(mensaje);
    }
}