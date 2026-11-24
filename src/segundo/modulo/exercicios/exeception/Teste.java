package segundo.modulo.exercicios.exeception;

import segundo.modulo.exercicios.exeception.dominio.UsuarioService;

public class Teste {
    public static void main(String[] args) {
        UsuarioService user = new UsuarioService();
        UsuarioService user2 = new UsuarioService();


        user2.cadastrar("Carlos", 18);
        user.cadastrar("Jose", 15);

    }
}
