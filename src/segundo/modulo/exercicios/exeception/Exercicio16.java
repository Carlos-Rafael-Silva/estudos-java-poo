package segundo.modulo.exercicios.exeception;


import segundo.modulo.exercicios.exeception.exception.ConexaoSimulada;

public class Exercicio16 {

    public static void main(String[] args) {

        try(ConexaoSimulada conexao = new ConexaoSimulada()) {
            conexao.enviarComando("Ler arquivo");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
