package biblioteca;

public class Livro {
    private final String titulo;
    private final String autor;
    private final String isbn;
    private boolean disponivel;

    public Livro(String titulo, String autor, String isbn){
        validarTexto(titulo, "Título");
        validarTexto(autor, "Autor");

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

    public boolean emprestarLivro(){
        if(disponivel){
            this.disponivel = false;
            return true;
        } else{
            return false;
        }
    }

    public boolean devolverLivro(){
        if(disponivel){
            return false;
        }
        this.disponivel = true;
        return true;
    }

    private void validarTexto(String valor, String campo){
        if(valor == null || valor.isBlank()){
            throw new IllegalArgumentException(campo + " não pode ser vazio");
        }
    }
}
