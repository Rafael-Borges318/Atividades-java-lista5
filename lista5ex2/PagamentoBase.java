package lista5ex2;

public abstract class PagamentoBase implements Pagamento {
    protected int id;
    protected String moeda;
    protected String descricao;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMoeda() {
        return moeda;
    }

    public void setMoeda(String moeda) {
        this.moeda = moeda;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    @Override
    public void processar(double valor) {

    }

    @Override
    public void estornar(String idTransacao) {

    }

    @Override
    public String toString() {
        return "PagamentoBase{" +
                "id=" + id +
                ", moeda='" + moeda + '\'' +
                ", descricao='" + descricao + '\'' +
                '}';
    }
}
