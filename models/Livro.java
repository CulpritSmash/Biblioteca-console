package biblioteca.models;

public class Livro {
    private final String titulo;
    private final String autor;
    private final String isbn;
    private boolean disponivel;

    public Livro(String titulo, String autor, String isbn){
        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
        this.disponivel = true;
    }

    public String getTitulo(){
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public String getIsbn(){
        return isbn;
    }

    public boolean isDisponivel(){
        return disponivel;
    }

}
