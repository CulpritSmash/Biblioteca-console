package biblioteca;

public class Livro {
    private String titulo;
    private String autor;
    private String isbn;
    private boolean disponivel;

    public Livro(String titulo, String autor, String isbn){
        setTitulo(titulo);
        setAutor(autor);
        setIsbn(isbn);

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

    public void setTitulo(String titulo){
        validarTexto(titulo, "Título");
        this.titulo = titulo;
    }

    public void setAutor(String autor){
        validarTexto(autor, "Autor");
        this.autor = autor;
    }

    public void setIsbn(String isbn){
        validarTexto(isbn, "ISBN");
        this.isbn = isbn;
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
