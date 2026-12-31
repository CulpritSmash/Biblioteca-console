package biblioteca.repositories.emprestimo;
import biblioteca.repositories.Repository;

import biblioteca.models.Emprestimo;
import java.util.List;
import java.util.ArrayList;

public class EmprestimoRepository extends Repository {
    public EmprestimoRepository(){
        super(new ArrayList<Emprestimo>());
    }
}
