package segundo.modulo.exercicios.exeception.exception;

public class EstoqueInsuficienteException extends Exception {
    public EstoqueInsuficienteException() {
        super("Estoque insuficiente");
    }

    public EstoqueInsuficienteException(String message) {
        super(message);
    }

    public EstoqueInsuficienteException(String message, Throwable cause) {
        super(message, cause);
    }
}
