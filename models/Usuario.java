package biblioteca.models;

import biblioteca.utilities.ValidadorUtils;

public class Usuario {
    private String nome;
    private String email;
    private String senha;
    private final Integer id;
    private static Integer contadorIdUsuario = 1;

    public Usuario(String nome, String email, String senha){
        if(senha.strip().length() < 8) throw new IllegalArgumentException("A senha deve conter ao menos 8 caracteres");
        ValidadorUtils.validarTexto(nome, "Nome");
        ValidadorUtils.validarTexto(email, "Email");
        ValidadorUtils.validarTexto(senha, "Senha");

        this.nome = nome;
        this.email = email;
        this.senha = senha;
        this.id = contadorIdUsuario;

        contadorIdUsuario++;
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

    public Integer getId(){
        return id;
    }

    public void setNome(String nome){
        this.nome = nome;
    }

    public void setEmail(String email){
        this.email = email;
    }
}
