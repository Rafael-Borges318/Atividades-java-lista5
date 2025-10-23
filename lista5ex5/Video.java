package lista5ex5;

public class Video extends MidiaBase implements Midia {
    private Integer duracao; // agora é Integer

    public Video(String titulo, String autor, String url, Integer duracao) {
        this.titulo = titulo;
        this.autor = autor;
        this.url = url;
        this.duracao = duracao;
    }

    @Override
    public void reproduzir() {
        super.reproduzir();
        System.out.println("Streaming 1080p: " + titulo + " por " + autor);
    }

    @Override
    public Integer duracao() {
        return duracao;
    }
}
