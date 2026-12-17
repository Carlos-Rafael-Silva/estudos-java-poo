package segundo.modulo.exercicios.exeception;


import segundo.modulo.exercicios.exeception.dominio.Usuario;
import segundo.modulo.exercicios.exeception.exception.EstoqueInsuficienteException;
import segundo.modulo.exercicios.exeception.exception.Produto;
import segundo.modulo.exercicios.exeception.exception.runtime.SenhaFracaException;

public class Exercicio18 {

    public static void main(String[] args) {
       Usuario usuario = new Usuario();

      try {
          usuario.definirSenha("");
      }catch (SenhaFracaException e){
          System.out.println(e.getMessage());
      }
    }
}
