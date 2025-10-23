package lista5ex5;

public class ArtigoNarrado extends MidiaBase implements Midia {
    private Integer duracao;

    public ArtigoNarrado(String titulo, String autor, String url, Integer duracao) {
        this.titulo = titulo;
        this.autor = autor;
        this.url = url;
        this.duracao = duracao;
    }

    @Override
    public void reproduzir() {
        super.reproduzir();
        System.out.println("tts carregado: " + titulo + " narrado por " + autor);
    }

    @Override
    public Integer duracao() {
        return duracao;
    }
}
