package biblioteca.services;

import biblioteca.exceptions.EmprestimoAtivoException;
import biblioteca.exceptions.LivroIndisponivelException;
import biblioteca.models.Emprestimo;
import biblioteca.repositories.emprestimo.EmprestimoRepository;
import biblioteca.models.Livro;
import biblioteca.models.Usuario;

import java.util.List;
import java.util.ArrayList;

public class EmprestimoService {
    private final EmprestimoRepository emprestimoRepository;

    public EmprestimoService(EmprestimoRepository emprestimoRepository){
        this.emprestimoRepository = emprestimoRepository;
    }

    public void emprestarLivro(Usuario usuario, Livro livro){
        if(livro.getExemplaresDisponiveis() == 0){
            throw new LivroIndisponivelException("Não tem unidades disponíveis desse livro.");
        }

        List<Emprestimo> historico = emprestimoRepository.buscarPorUsuarioELivro(usuario, livro);

        for(Emprestimo emprestimo : historico){
            if(emprestimo.isAtivo()){
                throw new EmprestimoAtivoException("Já existe um empréstimo ativo desse usuário e esse livro"); // Limite de 1 exemplar por usuário por vez
            }
        }

        new Emprestimo(usuario, livro);
    }
}
