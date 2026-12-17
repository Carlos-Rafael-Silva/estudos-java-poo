package segundo.modulo.aulas.exeception.dominio.teste.runtime;

import java.io.IOException;
import java.sql.SQLException;
import java.util.Scanner;


public class RuntimeExceptionTeste05 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String [] produto = new String[3];

        try {
            System.out.println("Qual é a posicao do array vc ta procurando:  ");
            int d = sc.nextInt();
            System.out.println(produto[d]);
        }catch (ArrayIndexOutOfBoundsException | IllegalArgumentException | ArithmeticException  e) {
            System.out.println("Erro ao tentar executar o programa!");
        }
    }
}
