package segundo.modulo.aulas.exeception.dominio.teste.exception;


import segundo.modulo.aulas.exeception.dominio.teste.exception.dominio.Leitor01;
import segundo.modulo.aulas.exeception.dominio.teste.exception.dominio.Leitor02;

import java.io.*;

//Aula 103 - Exceções pt 09 - Try with resources
public class ExceptionTeste03 {
    public static void main(String[] args) {
        lerArquivo();
    }

    public static void lerArquivo() {
        try (Leitor01 leitor01 = new Leitor01(); Leitor02 leitor02 = new Leitor02()) {


        } catch (Exception e) {
            e.getMessage();
        }
    }

    public static void lerArquivo2() {
        Reader reader = null;
        try {
            reader = new BufferedReader(new FileReader("teste.txt"));
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
        try {
            if (reader != null) {
                reader.close();
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

}
