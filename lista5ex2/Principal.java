package lista5ex2;

public class Principal {
    public static void main(String[] args) {
        Pagamento cartao = new PagamentoCartao();
        Pagamento pix = new PagamentoPix();
        Pagamento boleto = new PagamentoBoleto();

        cartao.processar(100.0);
        pix.processar(200.0);
        boleto.processar(300.0);


        cartao.estornar("001");
        pix.estornar("002");
        boleto.estornar("003");
    }
}
