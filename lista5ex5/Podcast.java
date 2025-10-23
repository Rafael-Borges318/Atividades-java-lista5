package lista5ex5;

public class Podcast extends MidiaBase implements Midia {
    private Integer duracao;

    public Podcast(String titulo, String autor, String url, Integer duracao) {
        this.titulo = titulo;
        this.autor = autor;
        this.url = url;
        this.duracao = duracao;
    }

    @Override
    public void reproduzir() {
        super.reproduzir();
        System.out.println("Buffer de áudio carregado: " + titulo + " por " + autor);
    }

    @Override
    public Integer duracao() {
        return duracao;
    }
}
