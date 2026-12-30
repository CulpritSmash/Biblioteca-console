package biblioteca;

import java.util.ArrayList;
import java.util.List;

public class Usuario {
    private String nome;
    private String email;
    private String senha;
    private List<Livro> livrosEmprestados;

    public Usuario(String nome, String email, String senha){
        setNome(nome);
        setEmail(email);
        validarTexto(senha, "Senha");
        if(senha.strip().length() < 8) throw new IllegalArgumentException("A senha deve conter ao menos 8 caracteres");

        this.senha = senha;
        this.livrosEmprestados = new ArrayList<>();
    }

    public String getNome(){
        return nome;
    }

    public String getEmail(){
        return email;
    }

    public String getSenha(){
        return senha;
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

    public void alterarSenha(String novaSenha){
        validarTexto(novaSenha, "Senha");

        if(novaSenha.strip().length() < 8){
            throw new IllegalArgumentException("A senha deve conter pelo menos 8 caracteres");
        }

        if(novaSenha.equals(senha)){
            throw new IllegalArgumentException("A nova senha não pode ser igual à anterior");
        }

        senha = novaSenha;
    }

}
