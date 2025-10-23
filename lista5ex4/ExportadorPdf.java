package lista5ex4;

public class ExportadorPdf extends ExportadorBase implements Exportador {
    @Override
    public String exportar(String dados, String destino) {
        super.exportar(dados, destino);
        String caminho = destino + "/relatorio.pdf";
        System.out.println("Exportando relatório PDF para: " + caminho);
        System.out.println("Dados: " + dados);
        return caminho;
    }
}