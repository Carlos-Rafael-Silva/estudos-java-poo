package segundo.modulo.aulas.exeception.dominio.teste.exception;

import segundo.modulo.aulas.exeception.dominio.teste.exception.dominio.LoginInvalidoException;

import java.util.Scanner;

public class LoginInvalidoExceptionTeste {
    public static void main(String[] args) {
        try {
            logar();
        } catch (LoginInvalidoException e) {
            e.printStackTrace();
        }
    }

    private static void logar() throws LoginInvalidoException {
        Scanner sc = new Scanner(System.in);

        String userDB = "Jason";
        String senha = "GTAVI";

        System.out.println("Usuario: ");
        String name = sc.nextLine();
        System.out.println("Senha: ");
        String password = sc.nextLine();

        if (!userDB.equals(name) || !password.equals(senha)) {
            throw new LoginInvalidoException("Usuario ou senha incorreto");

        }
        System.out.println("Usuario logado");
    }
}
