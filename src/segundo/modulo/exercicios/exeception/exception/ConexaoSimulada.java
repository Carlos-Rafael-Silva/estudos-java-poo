package segundo.modulo.exercicios.exeception.exception;



public class ConexaoSimulada implements AutoCloseable {

    public void enviarComando(String comando) {
        System.out.println("Executando comando: " + comando);
    }

    @Override
    public void close() throws Exception {
        System.out.println("Conexão simulada fechada.");
    }
}
