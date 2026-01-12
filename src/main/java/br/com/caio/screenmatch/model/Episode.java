package br.com.caio.screenmatch.model;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class Episode {
    private Integer season;
    String title;
    private Integer numberEpisode;
    private double rating;
    private LocalDate dateRelease;

    public Episode(Integer numberSeason, EpisodeData dataEpisode) {
        this.season = numberSeason;
        this.title = dataEpisode.title();
        this.numberEpisode = dataEpisode.numberEpisode();

        try {
            this.rating = Double.valueOf(dataEpisode.rating());
        } catch (NumberFormatException ex) {
            this.rating = 0;
        }

        try {
            this.dateRelease = LocalDate.parse(dataEpisode.dateRelease());
        } catch (DateTimeParseException ex) {
            this.dateRelease = null;
        }
    }

    public Integer getSeason() {
        return season;
    }

    public void setSeason(Integer season) {
        this.season = season;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Integer getNumber() {
        return numberEpisode;
    }

    public void setNumber(Integer numberEpisode) {
        this.numberEpisode = numberEpisode;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public LocalDate getDateRelease() {
        return dateRelease;
    }

    public void setDateRelease(LocalDate dateRelease) {
        this.dateRelease = dateRelease;
    }

    @Override
    public String toString() {
        return "season=" + season +
                ", title='" + title + '\'' +
                ", numberEpisode=" + numberEpisode +
                ", rating=" + rating +
                ", dateRelease=" + dateRelease;
    }
}
