package segundo.modulo.exercicios.exeception.exception;

import java.io.IOException;

public class LeitorConfiguracao {
    public String carregarPorta(String caminhoArquivo) throws IOException {
        if (caminhoArquivo == null || caminhoArquivo.isBlank()) {
            throw new IOException("Caminho do arquivo de configuração não informado.");
        }else {
            return "8080";
        }
    }

}
