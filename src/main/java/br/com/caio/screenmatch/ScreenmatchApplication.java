package br.com.caio.screenmatch;

import br.com.caio.screenmatch.model.SeriesData;
import br.com.caio.screenmatch.service.ConsumeAPI;
import br.com.caio.screenmatch.service.DataConverter;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ScreenmatchApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(ScreenmatchApplication.class, args);
	}

    @Override
    public void run(String... args) throws Exception {
        var consumeAPI = new ConsumeAPI();

        var json = consumeAPI.getData("https://www.omdbapi.com/?t=gilmore+girls&apikey=7479d2d3");
//        System.out.println(json);
//        json = consumeAPI.getData("https://coffee.alexflipnote.dev/random.json");
        System.out.println(json);

        DataConverter converter = new DataConverter();
        SeriesData data = converter.getData(json, SeriesData.class);
        System.out.println(data);
    }
}
