package entidades;

import java.util.Set;
import java.util.TreeSet;

public class Catalogo <T extends Filme>{
    Set<T> filmes = new TreeSet<>();

    // Getter e Setter
    public Set<T> getFilmes() {
        return filmes;
    }

    public void setFilmes(Set<T> filmes) {
        this.filmes = filmes;
    }

    // Construtor
    public Catalogo(Set<T> filmes) {
        this.filmes = filmes;
    }

    // Metodo para adicionar um file no "Set"
    public void adicionarFilme(T filme) {
        filmes.add(filme);
    }
}
