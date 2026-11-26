package segundo.modulo.aulas.exeception.dominio.teste.exception;

import java.io.File;
import java.io.IOException;

public class ExceptionTeste02 {
    public static void main(String[] args) {

    }

    private static void criarNovoArquivo() throws IOException { //Impore a quem chem o metodo fazer o trtamento de erro
        //Quando usar: quando o metodo for privado, pode se ter uma nocao de quem vai chamar ai usar o try/catch
        //Quando é publico não tem ideia de quem vai chamar entao se usa throws
        try {
            File file = new File("src/projeto/teste.txt");
            boolean isnewFile = file.createNewFile();
            System.out.println("Arquivo criado " + isnewFile);
        } catch (IOException e) {
            e.printStackTrace();
            throw e;
        }
    }
}
