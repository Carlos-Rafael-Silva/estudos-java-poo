package segundo.modulo.aulas.exeception.dominio.teste.runtime;

public class RuntimeExceptionTeste03 {
    public static void main(String[] args) {
        try {
            System.out.println("Abrindo arquivo");
            System.out.println("Escrevendo dados no arquivo");
            throw new RuntimeException();
//            System.out.println("Fechando o arquivo");
        } catch (Exception e) {
            e.printStackTrace();

        } finally {
            System.out.println("Fechando recurso liberado pelo S.O");
        }
    }
}
