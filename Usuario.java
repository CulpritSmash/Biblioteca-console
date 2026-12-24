package biblioteca;

import java.util.ArrayList;
import java.util.List;

public class Usuario {
    private String nome;
    private String email;
    private List<Livro> livrosEmprestados;

    public Usuario(String nome, String email){
        setNome(nome);
        setEmail(email);

        this.livrosEmprestados = new ArrayList<>();
    }

    public String getNome(){
        return nome;
    }

    public String getEmail(){
        return email;
    }

    public List<Livro> getLivrosEmprestados(){
        return new ArrayList<>(livrosEmprestados);
    }

    public void setNome(String nome){
        validarTexto(nome, "Nome");
        this.nome = nome;
    }

    public void setEmail(String email){
        validarTexto(email, "Email");
        this.email = email;
    }

    private void validarTexto(String valor, String campo){
        if(valor == null || valor.isBlank()){
            throw new IllegalArgumentException(campo + " não pode ser vazio");
        }
    }

    public boolean emprestarLivro(Livro livro){
        if(livro == null || livrosEmprestados.contains(livro)){
            return false;
        }

        if(!livro.emprestarLivro()){
            return false;
        }

        livrosEmprestados.add(livro);
        return true;
    }

    public boolean devolverLivro(Livro livro){
        if(livro == null || !livrosEmprestados.contains(livro)){
            return false;
        }

        if(!livro.devolverLivro()){
            return false;
        }

        return true;
    }

}
