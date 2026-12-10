package exception;

/**
 * Error controlado de una regla de negocio o de una validacion.
 * La capa de presentacion la captura y muestra el mensaje al usuario.
 */
public class NegocioException extends Exception {

    private static final long serialVersionUID = 1L;

    public NegocioException(String mensaje) {
        super(mensaje);
    }
}
