package biblioteca.models;

public class Livro {
    private final String titulo;
    private final String autor;
    private final String isbn;
    private boolean disponivel;
    private final Integer id;
    private Integer quantidadeDeExemplares;
    private Integer exemplaresDisponiveis;
    private static Integer contadorIdLivro = 1;

    public Livro(String titulo, String autor, String isbn, int quantidadeDeExemplares){
        if(quantidadeDeExemplares <= 0){
            throw new IllegalArgumentException("O livro não pode ser criado com 0 exemplares ou quantidade negativa de exemplares");
        }

        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
        this.disponivel = true;
        this.id = contadorIdLivro;
        this.quantidadeDeExemplares = quantidadeDeExemplares;
        this.exemplaresDisponiveis = quantidadeDeExemplares;

        contadorIdLivro++;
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

    public Integer getId() { return id; }

    public Integer getQuantidadeDeExemplares(){
        return quantidadeDeExemplares;
    }

    public Integer getExemplaresDisponiveis(){
        return exemplaresDisponiveis;
    }

}
