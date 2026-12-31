package biblioteca.utilities;

public class ValidadorUtils {
    public static void validarTexto(String valor, String campo){
        if(valor == null || valor.isBlank()){
            throw new IllegalArgumentException(campo + " não pode ser null ou vazio.");
        }
    }
}
