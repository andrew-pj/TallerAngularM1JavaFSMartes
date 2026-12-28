package co.huellaamiga.api.solicitud;

// La persona tiene sesión válida, pero está intentando tocar algo de otra persona (403).
public class AccesoDenegadoException extends RuntimeException {

    public AccesoDenegadoException(String mensaje) {
        super(mensaje);
    }
}
