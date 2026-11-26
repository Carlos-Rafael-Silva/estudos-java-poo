package segundo.modulo.exercicios.exeception;

import segundo.modulo.exercicios.exeception.exception.LeitorConfiguracao;

import java.io.IOException;

public class Teste03 {
    public static void main(String[] args) {
        LeitorConfiguracao leitorConfiguracao = new LeitorConfiguracao();
        try {
            String s= leitorConfiguracao.carregarPorta("");
            System.out.println(s);
        } catch (IOException e) {
            String message = e.getMessage();
            System.out.println(message);
        }
    }
}
