package biblioteca.models;

import java.time.LocalDateTime;
import java.time.LocalDate;
import java.util.Objects;

public class Emprestimo {
    private final LocalDateTime dataDeRetirada;
    private final LocalDateTime dataDeDevolucao;
    private final LocalDate prazoDeDevolucao;
    private final Usuario usuarioDevedor;
    private final Livro livroEmprestado;
    private final Integer id;
    private static Integer contadorId = 1;

    public Emprestimo(Usuario usuarioDevedor, Livro livroEmprestado){
        this.usuarioDevedor = Objects.requireNonNull(usuarioDevedor, "O empréstimo deve possuir um usuário não null.");
        this.livroEmprestado = Objects.requireNonNull(livroEmprestado, "O empréstimo deve possuir um livro não null.");
        this.prazoDeDevolucao = LocalDate.now().plusDays(30);
        this.dataDeRetirada = LocalDateTime.now();
        this.dataDeDevolucao = null;
        this.id = contadorId;

        contadorId++;
    }

    public Usuario getUsuarioDevedor(){
        return usuarioDevedor;
    }

    public Livro getLivroEmprestado(){
        return livroEmprestado;
    }

    public boolean isAtivo(){
        return dataDeDevolucao == null;
    }
}
