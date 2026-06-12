package org.lapaloma.examen.aaee.excepcion;

public class CocheNoEncontradoException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    public CocheNoEncontradoException(String mensaje) {
        super(mensaje);
    }
}
