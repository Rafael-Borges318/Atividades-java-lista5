package lista5ex4;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

public class ExportadorFactory {
    private static final Map<String, Supplier<Exportador>> mapa = new HashMap<>();

    static {
        mapa.put("csv", ExportadorCsv::new);
        mapa.put("pdf", ExportadorPdf::new);
        mapa.put("html", ExportadorHtml::new);
    }

    public static Exportador criar(String tipo) {
        Supplier<Exportador> fornecedor = mapa.get(tipo.toLowerCase());
        if (fornecedor == null) {
            throw new IllegalArgumentException("Tipo de exportação desconhecido: " + tipo);
        }
        return fornecedor.get();
    }
}

