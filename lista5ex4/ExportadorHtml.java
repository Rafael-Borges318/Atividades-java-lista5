package lista5ex4;

public class ExportadorHtml extends ExportadorBase implements Exportador {
    @Override
    public String exportar(String dados, String destino) {
        super.exportar(dados, destino);
        String caminho = destino + "/relatorio.html";
        System.out.println("Exportando relatório HTML para: " + caminho);
        System.out.println("Dados: " + dados);
        return caminho;
    }
}
