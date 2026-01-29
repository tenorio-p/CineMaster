package entidades;

public abstract class Filme implements Comparable<Filme>{

    private int id;
    private String titulo;
    private String genero;
    private double avaliacao;

    // Getters e Stters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public double getAvaliacao() {
        return avaliacao;
    }

    public void setAvaliacao(double avaliacao) {
        this.avaliacao = avaliacao;
    }

    // Construtor
    public Filme(int id, String titulo, String genero, double avaliacao) {
        this.id = id;
        this.titulo = titulo;
        this.genero = genero;
        this.avaliacao = avaliacao;
    }

    // Metodo para calcular o valor do catálogo nas classes filhas
    public abstract double calcularValorCatalogo();

    @Override // Metodo Comparable
    public int compareTo(Filme o) {
        int comp = Double.compare(o.avaliacao, this.avaliacao);
        if (comp != 0) {
            return comp;
        }
        return this.titulo.compareTo(o.titulo);
    }

    @Override
    public String toString() {
        return "Filme{" +
                "id=" + id +
                ", titulo='" + titulo + '\'' +
                ", genero='" + genero + '\'' +
                ", avaliacao=" + avaliacao +
                '}';
    }

}
