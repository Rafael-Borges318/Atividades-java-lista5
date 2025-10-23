package lista5ex1;

public abstract class AvisoBase implements Aviso {
    protected int id;
    protected String data;
    protected String ultimaFalha;


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public String getUltimaFalha() {
        return ultimaFalha;
    }

    public void setUltimaFalha(String ultimaFalha) {
        this.ultimaFalha = ultimaFalha;
    }

    @Override
    public void enviar(String mensagem, String destino) {
        
    }

    @Override
    public String status() {
        return "";
    }

    @Override
    public String toString() {
        return "AvisoBase{" +
                "id=" + id +
                ", data='" + data + '\'' +
                ", ultimaFalha='" + ultimaFalha + '\'' +
                '}';
    }
}

