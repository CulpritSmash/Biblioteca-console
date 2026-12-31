package biblioteca.repositories.livro;

import biblioteca.repositories.Repository;
import biblioteca.models.Livro;

import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.ArrayList;

public class LivroRepository {
    private Map<Integer, Livro> livros = new HashMap<Integer, Livro>();

    public void adicionar(Livro livro){
        if(livros.containsKey(livro.getId())){
            throw new IllegalArgumentException("Livro já cadastrado");
        }

        livros.put(livro.getId(), livro);
    }

    public Livro buscarPorId(Integer id){
        if(id < 1 || !livros.containsKey(id)){
            throw new IllegalArgumentException("Livro não encontrado");
        }

        return livros.get(id);
    }

    public void remover(Integer id){
        Livro removido = livros.remove(id);

        if(removido == null){
            throw new IllegalArgumentException("Livro não encontrado");
        }
    }

    public List<Livro> listarTodos(){
        return List.copyOf(livros.values());
    }
}
