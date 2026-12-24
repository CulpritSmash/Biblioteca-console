package biblioteca;
import java.util.ArrayList;
import java.util.List;

public class Biblioteca {
    private List<Usuario> usuariosCadastrados;

    public Biblioteca(){
        this.usuariosCadastrados = new ArrayList<>();
    }

    public Usuario cadastrarUsuario(String nome, String email, String senha){
        Usuario cadastrado = new Usuario(nome, email, senha);

        for(Usuario usuario : usuariosCadastrados){
            if(usuario.getEmail().equals(cadastrado.getEmail())){
                throw new IllegalArgumentException("Um usuário com esse email já está cadastrado no sistema.");
            }
        }

        usuariosCadastrados.add(cadastrado);

        return cadastrado;
    }

    public List<Usuario> listarUsuariosCadastrados(){
        return List.copyOf(usuariosCadastrados);
    }

}
