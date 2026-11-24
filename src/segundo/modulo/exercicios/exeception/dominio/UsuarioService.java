package segundo.modulo.exercicios.exeception.dominio;

public class UsuarioService {

    public void cadastrar(String nome, int idade) {
        if (idade < 18) {
            throw new IllegalArgumentException("Usuário deve ter pelo menos 18 anos.");
        }

        System.out.format("Usuário %s cadastrado com sucesso", nome);

    }
}
