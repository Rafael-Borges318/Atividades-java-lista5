package lista5ex2;

public class PagamentoCartao extends PagamentoBase implements Pagamento {
    @Override
    public void processar(double valor) {
        super.processar(valor);
        double taxaFixa = 2.5;
        double taxaPorcentagem = valor * 0.05;
        double total = valor + taxaFixa + taxaPorcentagem;
        System.out.println("Pagamento com cartao processado. Valor total: R$ " + total);
    }

    @Override
    public void estornar(String idTransacao) {
        super.estornar(idTransacao);
        System.out.println("Estorno do pagamento no cartao - id: " + idTransacao);
    }
}
