package segundo.modulo.exercicios.exeception.exception.runtime;

public class SenhaFracaException extends RuntimeException{
    public SenhaFracaException() {
    }

    public SenhaFracaException(String message) {
        super(message);
    }

    public SenhaFracaException(String message, Throwable cause) {
        super(message, cause);
    }
}
