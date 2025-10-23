package lista5ex2;

public class PagamentoPix extends PagamentoBase implements Pagamento {
    @Override
    public void processar(double valor) {
        super.processar(valor);
        System.out.println("Pagamento via pix aprovado instantaneamente. Valor: R$ " + valor);
    }

    @Override
    public void estornar(String idTransacao) {
        super.estornar(idTransacao);
        System.out.println("Estorno do pagamento via pix - id: " + idTransacao);
    }
}


