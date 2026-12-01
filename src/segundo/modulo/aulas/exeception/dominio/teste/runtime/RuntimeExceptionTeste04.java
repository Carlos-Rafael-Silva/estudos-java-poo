package segundo.modulo.aulas.exeception.dominio.teste.runtime;

import java.io.IOException;
import java.sql.SQLDataException;
import java.sql.SQLException;

//Aula 101 - Exceções pt 07 - Capturando múltiplas exceções
public class RuntimeExceptionTeste04 {
    public static void main(String[] args) {
        //Multiplos catch
        try {
            throw new RuntimeException();
        } catch (IllegalArgumentException e) {
            e.getMessage();
        } catch (ArithmeticException e) {
            e.getMessage();
        } catch (NullPointerException e) {
            e.getMessage();
        }
        try {
            capturarExecption();
        }catch (Exception e) {
            e.getMessage();
        }
    }

    //Metodo throws
    private static void capturarExecption() throws NullPointerException, SQLException {

    }

    //Multi-catch (|
    private static void capturarExecptions()  {
        try {
            if (false) throw new IOException("Erro de arquivo");
            if (false) throw new SQLException("Erro de banco");
        }catch (IOException | SQLException ex) {
            ex.getMessage();
        }

    }
}
