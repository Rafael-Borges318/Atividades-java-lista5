package lista5ex4;

public class Principal {
    public static void main(String[] args) {
        String dados = "id, Nome, Valor1, Rafael, 25002, Laura, 3100";
        String destino = "C:/relatorios";

        String[] tipos = {"csv", "pdf", "html"};

        for (String tipo : tipos) {
            Exportador exportador = ExportadorFactory.criar(tipo);
            String caminhoGerado = exportador.exportar(dados, destino);
            System.out.println("Arquivo gerado em: " + caminhoGerado);

        }
    }
}
