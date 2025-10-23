package lista5ex4;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public abstract class ExportadorBase implements Exportador {
    protected String titulo;
    protected String rodape;

    public ExportadorBase() {
        this.titulo = "Relatório de Dados";
        this.rodape = "Gerado em " + LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
    }

    public String getTitulo() {
        return titulo;
    }

    public String getRodape() {
        return rodape;
    }

    @Override
    public String exportar(String dados, String destino) {
        return "";
    }

    @Override
    public String toString() {
        return "ExportadorBase{" +
                "titulo='" + titulo + '\'' +
                ", rodape='" + rodape + '\'' +
                '}';
    }
}
