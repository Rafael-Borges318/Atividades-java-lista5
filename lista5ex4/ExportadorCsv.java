package lista5ex4;

public class ExportadorCsv extends ExportadorBase implements Exportador {
    @Override
    public String exportar(String dados, String destino) {
        super.exportar(dados, destino);
        String caminho = destino + "/relatorio.csv";
        System.out.println("Exportando relatório CSV para: " + caminho);
        System.out.println("Dados: " + dados);
        return caminho;
    }
}
