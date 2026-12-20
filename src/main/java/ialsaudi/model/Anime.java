package ialsaudi.model;

import java.math.BigDecimal;

public class Anime {

    private Long id;
    private String title;
    private String genre;
    private Integer releaseYear;
    private Integer episodes;
    private BigDecimal rating;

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
}