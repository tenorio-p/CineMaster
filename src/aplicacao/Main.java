package aplicacao;

import entidades.Catalogo;
import entidades.Filme;
import entidades.FilmeNormal;
import entidades.FilmePremium;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TreeSet;

public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);

        Catalogo<Filme> catalogoFilme = new Catalogo<>(new TreeSet<>());
        catalogoFilme.adicionarFilme(new FilmeNormal(1, "Pelados com a Mão no Bolso", "Ação", 9.9));
        catalogoFilme.adicionarFilme(new FilmeNormal(2, "Fuga dos Pintinhos", "Aventura", 8.9));
        catalogoFilme.adicionarFilme(new FilmePremium(3, "Bolsonaro e Lula", "Romance", 10.0));
        catalogoFilme.adicionarFilme(new FilmeNormal(4, "Como se Tornar Dev", "Ação", 9.7));
        catalogoFilme.adicionarFilme(new FilmePremium(5, "Mamute do Deserto", "Comédia", 9.6));
        catalogoFilme.adicionarFilme(new FilmePremium(6, "Galinha da Angola", "Ficção", 9.6));

        Map<String, Double> gastosPorGenero = new HashMap<>();

        // Percorrendo o Set dentro do catálogo
        for (Filme f : catalogoFilme.getFilmes()) {
            String genero = f.getGenero();
            double custoFilme = f.calcularValorCatalogo();

            // Lógica do Mapa que pega o que já tem ou começa com 0.0
            double totalAcumulado = gastosPorGenero.getOrDefault(genero, 0.0);

            // Soma o custo do filme atual ao total do gênero
            gastosPorGenero.put(genero, totalAcumulado + custoFilme);
        }

        // Imprimindo o Catálogo (já sairá ordenado por nota devido ao TreeSet + compareTo)
        System.out.println("--- CATÁLOGO ORDENADO POR NOTA ---");
        for (Filme f : catalogoFilme.getFilmes()) {
            System.out.println(f + " | Custo: R$" + f.calcularValorCatalogo());
        }

        System.out.println("\n--- GASTOS TOTAIS POR GÊNERO ---");
        gastosPorGenero.forEach((genero, total) -> {
            System.out.println("Gênero: " + genero + " | Total Licenciamento: R$" + total);
        });

    }
}