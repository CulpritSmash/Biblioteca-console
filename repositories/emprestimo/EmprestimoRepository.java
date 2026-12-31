package biblioteca.repositories.emprestimo;
import biblioteca.repositories.Repository;

import biblioteca.models.Emprestimo;
import biblioteca.models.Usuario;
import biblioteca.models.Livro;

import java.util.List;
import java.util.ArrayList;

public class EmprestimoRepository extends Repository<Emprestimo> {
    public EmprestimoRepository(){
        super(new ArrayList<Emprestimo>());
    }

    public List<Emprestimo> buscarPorUsuario(Usuario usuario){
        List<Emprestimo> encontrados = new ArrayList<>();

        for(Emprestimo emprestimo : dados){
            Integer idUsuarioDevedor = emprestimo.getUsuarioDevedor().getId();

            if(idUsuarioDevedor.equals(usuario.getId())){
               encontrados.add(emprestimo);
            }
        }

        return List.copyOf(encontrados);
    }

    public List<Emprestimo> buscarPorUsuarioELivro(Usuario usuario, Livro livro){
        List<Emprestimo> encontrados = new ArrayList<>();

        for(Emprestimo emprestimo : dados){
            Integer idUsuarioDevedor = emprestimo.getUsuarioDevedor().getId();
            Integer idLivroDevedor = emprestimo.getLivroEmprestado().getId();

            if(idUsuarioDevedor.equals(usuario.getId()) && idLivroDevedor.equals(livro.getId())){
                encontrados.add(emprestimo);
            }
        }

        return List.copyOf(encontrados);
    }
}
