package segundo.modulo.aulas.exeception.dominio.teste.exception.dominio;

public class Leitor01 implements AutoCloseable {

    @Override
    public void close() throws Exception {
        System.out.println("Fechando o leito 1");
    }

}
