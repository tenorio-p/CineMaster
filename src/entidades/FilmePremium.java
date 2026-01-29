package entidades;

public class FilmePremium extends Filme {
    // Construtor
    public FilmePremium(int id, String titulo, String genero, double avaliacao) {
        super(id, titulo, genero, avaliacao);
    }

    // Metodo para calcular o catalogo de acordo com sua avaliacao
    @Override
    public double calcularValorCatalogo() {
        return 100.0 + (getAvaliacao() * 10);
    }

}
