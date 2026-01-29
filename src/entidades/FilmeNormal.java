package entidades;

public class FilmeNormal extends Filme {
    // Construtor
    public FilmeNormal(int id, String titulo, String genero, double avaliacao) {
        super(id, titulo, genero, avaliacao);
    }

    // Metodo para calcular o catalogo
    @Override
    public double calcularValorCatalogo() {
        return 100.0;
    }

}
