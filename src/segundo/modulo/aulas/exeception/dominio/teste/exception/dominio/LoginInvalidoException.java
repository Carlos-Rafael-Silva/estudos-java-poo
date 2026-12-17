package segundo.modulo.aulas.exeception.dominio.teste.exception.dominio;

public class LoginInvalidoException extends Exception {
    public LoginInvalidoException() {
        System.out.println("Login invalido");
    }

    public LoginInvalidoException(String message) {
        super(message);
    }
}
