package lista5ex2;

public class PagamentoBoleto extends PagamentoBase implements Pagamento {
    @Override
    public void processar(double valor) {
        super.processar(valor);
        System.out.println("Boleto gerado. Pagamento será compensado amanhã. Valor: R$ " + valor);
    }

    @Override
    public void estornar(String idTransacao) {
        super.estornar(idTransacao);
        System.out.println("Estorno do pagamento via boleto - id: " + idTransacao);
    }
}


