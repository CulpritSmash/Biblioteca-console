package biblioteca.emprestimo;
import biblioteca.livro.Livro;
import biblioteca.usuario.Usuario;

import java.time.LocalDate;
import java.util.Objects;

public class Emprestimo {
    private final LocalDate dataDeRetirada;
    private final LocalDate dataDeDevolucao;
    private final LocalDate prazoDeDevolucao;
    private final Usuario usuarioDevedor;
    private final Livro livroEmprestado;

    public Emprestimo(Usuario usuarioDevedor, Livro livroEmprestado){
        this.usuarioDevedor = Objects.requireNonNull(usuarioDevedor, "O empréstimo deve possuir um usuário não null.");
        this.livroEmprestado = Objects.requireNonNull(livroEmprestado, "O empréstimo deve possuir um livro não null.");
        this.prazoDeDevolucao = LocalDate.now().plusDays(30);
        this.dataDeRetirada = LocalDate.now();
        this.dataDeDevolucao = null;
    }
}
