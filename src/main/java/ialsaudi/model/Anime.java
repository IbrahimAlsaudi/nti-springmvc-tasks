package ialsaudi.model;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public class Anime {

    private Long id;
    @NotBlank
    private String title;
    @NotBlank
    private String genre;
    @NotNull
    @Min(1900) @Max(2100)
    private Integer releaseYear;
    @NotNull
    @Positive
    private Integer episodes;
    @NotNull
    @Positive
    private BigDecimal rating;

    public Anime() {

    }

    public Anime(Long id, String title, String genre,
                 Integer releaseYear, Integer episodes,
                 BigDecimal rating) {
        this.id = id;
        this.title = title;
        this.genre = genre;
        this.releaseYear = releaseYear;
        this.episodes = episodes;
        this.rating = rating;
    }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getGenre() { return genre; }
    public Integer getReleaseYear() { return releaseYear; }
    public Integer getEpisodes() { return episodes; }
    public BigDecimal getRating() { return rating; }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public void setReleaseYear(Integer releaseYear) {
        this.releaseYear = releaseYear;
    }

    public void setEpisodes(Integer episodes) {
        this.episodes = episodes;
    }

    public void setRating(BigDecimal rating) {
        this.rating = rating;
    }

    public void setId(Long id) {
        this.id = id;
    }
}