package br.com.caio.screenmatch.principal;

import br.com.caio.screenmatch.model.Episode;
import br.com.caio.screenmatch.model.EpisodeData;
import br.com.caio.screenmatch.model.SeasonData;
import br.com.caio.screenmatch.model.SeriesData;
import br.com.caio.screenmatch.service.ConsumeAPI;
import br.com.caio.screenmatch.service.DataConverter;

import java.util.*;
import java.util.stream.Collectors;

public class Principal {
    private Scanner input = new Scanner(System.in);
    private ConsumeAPI consume = new ConsumeAPI();
    private DataConverter converter = new DataConverter();

    private final String ADDRESS = "https://www.omdbapi.com/?t=";
    private final String API_KEY = "&apikey=7479d2d3";

    public void showMenu() {
        System.out.println("Digite o nome da serie para busca: ");
        var serieName = input.nextLine();
        var json = consume.getData(ADDRESS + serieName.replace(" ", "+") + API_KEY);
        SeriesData data = converter.getData(json, SeriesData.class);
        System.out.println(data);

        List<SeasonData> seasons = new ArrayList<>();

        for (int i = 1; i <= data.totalSeasons(); i++) {
            json = consume.getData(ADDRESS + serieName.replace(" ", "+") + "&season=" + i + API_KEY);
            SeasonData seasonData = converter.getData(json, SeasonData.class);
            seasons.add(seasonData);
        }
        seasons.forEach(System.out::println);

        for (int i = 0; i < data.totalSeasons(); i++) {
            List<EpisodeData> seasonEpisodes = seasons.get(i).episodes();

            for (int j = 0; j < seasonEpisodes.size(); j++) {
                System.out.println(seasonEpisodes.get(j).title());
            }
        }

        seasons.forEach(t -> t.episodes().forEach(e -> System.out.println(e.title())));

//        List<String> names = Arrays.asList("Caio", "Edu", "Paulo", "Nico");
//
//        names.stream()
//                .sorted()
//                .limit(3)
//                .filter(c -> c.startsWith("C"))
//                .map(c -> c.toUpperCase())
//                .forEach(System.out::println);

        List<EpisodeData> episodesData = seasons.stream()
                .flatMap(s -> s.episodes().stream())
                .collect(Collectors.toList());

//        System.out.println("\n TOP 10 EPISODES");
////        episodesData.stream()
////                .filter(e -> !e.rating().equalsIgnoreCase("N/A"))
////                .peek( e -> System.out.println("Primeiro filtro(N/A) " + e))
////                .sorted(Comparator.comparing(EpisodeData::rating).reversed())
////                .peek( e -> System.out.println("Ordenação " + e))
////                .limit(10)
////                .peek( e -> System.out.println("Limite " + e))
////                .map(e -> e.title().toUpperCase())
////                .peek( e -> System.out.println("Mapeamento " + e))
////                .forEach(System.out::println);

        List<Episode> episodes = seasons.stream()
                .flatMap(s -> s.episodes().stream()
                .map(d -> new Episode(s.number(), d))
                ).collect(Collectors.toList());

        episodes.forEach(System.out::println);

//        System.out.println("Digite o titulo do episodio para busca: ");
//        var searchEpisodeTitle = input.nextLine();
//        Optional<Episode> searchedEpisode = episodes.stream()
//                .filter(e -> e.getTitle().toUpperCase().contains(searchEpisodeTitle.toUpperCase()))
//                .findFirst();
//        if (searchedEpisode.isPresent()) {
//            System.out.println("Episodio encontrado!");
//            System.out.println("Temporada: " + searchedEpisode.get().getSeason());
//        } else {
//            System.out.println("Episodio não encontrado");
//        }
//
//        System.out.println("A partir de que ano você deseja ver os episodios? ");
//        var yearSearchEpisode = input.nextInt();
//        input.nextLine();
//
//        LocalDate dateSearch = LocalDate.of(year, 1, 1);
//
//        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
//        episodes.stream()
//                .filter(e -> e.getDateRelease() != null && e.getDateRelease().isAfter(dateSearch))
//                .forEach(e -> System.out.println(
//                        "Season: " + e.getSeason() +
//                                " Episode: " + e.getTitle() +
//                                " Date relase: " + e.getDateRelease().format(formatter)
//                ));

        Map<Integer, Double> ratingsPerSeason = episodes.stream()
                .filter(e -> e.getRating() > 0.0)
                .collect(Collectors.groupingBy(Episode::getSeason,
                        Collectors.averagingDouble(Episode::getRating)));
        System.out.println(ratingsPerSeason);

        DoubleSummaryStatistics est = episodes.stream()
                .filter(e -> e.getRating() > 0.0)
                .collect(Collectors.summarizingDouble(Episode::getRating));

        System.out.println("Media: " +  est.getAverage());
        System.out.println("Melhor episodio: " + est.getMax());
        System.out.println("Pior episodio: " + est.getMin());
        System.out.println("Quantidade de episodios: " + est.getCount());
    }
}
