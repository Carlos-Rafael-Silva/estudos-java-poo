package segundo.modulo.exercicios.exeception;


import segundo.modulo.exercicios.exeception.exception.ConexaoSimulada;
import segundo.modulo.exercicios.exeception.exception.EstoqueInsuficienteException;
import segundo.modulo.exercicios.exeception.exception.Produto;

public class Exercicio17 {

    public static void main(String[] args) {
        Produto produto = new Produto();
        produto.setNome("Pao");
        produto.setQuantidadeemEstoque(5);
        try {
            produto.comprar(10);
        } catch (EstoqueInsuficienteException e) {
            System.out.println(e.getMessage());
        }
    }
}
