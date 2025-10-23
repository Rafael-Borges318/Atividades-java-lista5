package lista5ex3;

public abstract class FreteBase implements Frete {
    protected String tipo;
    protected String cepDestino;

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getCepDestino() {
        return cepDestino;
    }

    public void setCepDestino(String cepDestino) {
        this.cepDestino = cepDestino;
    }

    public boolean validarCep(String cep) {
        return cep != null && cep.matches("\\d{8}");
    }

    @Override
    public double valor(double peso, String cep) {
        return 0;
    }

    @Override
    public int prazo(String cep) {
        return 0;
    }

    @Override
    public String toString() {
        return "FreteBase{" +
                "tipo='" + tipo + '\'' +
                ", cepDestino='" + cepDestino + '\'' +
                '}';
    }
}
