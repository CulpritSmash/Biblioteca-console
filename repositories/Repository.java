package biblioteca.repositories;

import java.util.Collection;

public abstract class Repository<T> {
    protected Collection<T> dados;

    public Repository(Collection<T> dados){
        this.dados = dados;
    }

    public void adicionar(T objeto){
        dados.add(objeto);
    }
}
