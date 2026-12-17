package segundo.modulo.exercicios.exeception.dominio;

import segundo.modulo.exercicios.exeception.exception.runtime.SenhaFracaException;

public class Usuario {
    public void definirSenha(String senha) {
        if (senha == null || senha.length() <= 8) {
            throw new SenhaFracaException("A senha nao pode ser nula e ter que ter 8 caracteres");
        }
        boolean resultado = senha.chars().anyMatch(Character::isDigit);
        if (!resultado) {
            throw new SenhaFracaException("A senha tem que conter numero");
        }

    }
}


