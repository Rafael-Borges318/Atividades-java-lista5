package lista5ex5;

public abstract class MidiaBase implements Midia {
    protected String titulo;
    protected String autor;
    protected String url;

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    @Override
    public void reproduzir() {
        
    }

    @Override
    public Integer duracao() {
        return 0;
    }

    @Override
    public String toString() {
        return "Título: " + titulo + " | Autor: " + autor + " | URL: " + url;
    }
}
