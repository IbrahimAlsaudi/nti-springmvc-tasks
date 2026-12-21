package ialsaudi.repository;

import ialsaudi.model.Anime;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class AnimeRepository {

    private final JdbcTemplate jdbcTemplate;

    public AnimeRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<Anime> animeRowMapper = (rs, rowNum) ->
            new Anime(
                    rs.getLong("id"),
                    rs.getString("title"),
                    rs.getString("genre"),
                    rs.getInt("release_year"),
                    rs.getInt("episodes"),
                    rs.getBigDecimal("rating")
            );

    public List<Anime> findAll() {

        String sql = """
                SELECT id, title, genre, release_year, episodes, rating
                FROM animes
                ORDER BY id
                """;

        return jdbcTemplate.query(sql, animeRowMapper);
    }

    public Anime findById(Long id) {

        String sql = """
                SELECT id, title, genre, release_year, episodes, rating
                FROM animes
                WHERE id = ?
                """;

        return jdbcTemplate.queryForObject(sql, animeRowMapper, id);
    }

    public Anime save(Anime anime) {

        String sql = """
        INSERT INTO animes (title, genre, release_year, episodes, rating)
        VALUES (?, ?, ?, ?, ?)
        RETURNING *
        """;

        return jdbcTemplate.queryForObject(
                sql,
                animeRowMapper,
                anime.getTitle(),
                anime.getGenre(),
                anime.getReleaseYear(),
                anime.getEpisodes(),
                anime.getRating()
        );

    }

    public int deleteAnime(Long id) {
        String sql = """
    DELETE FROM animes
    WHERE id = ?
    """;

        return jdbcTemplate.update(
                sql,
                id
        );
    }

    public Anime update(Anime anime) {

        String sql = """
        UPDATE animes
        SET title = ?, genre = ?, release_year = ?, episodes = ?, rating = ?
        WHERE id = ?
        RETURNING id, title, genre, release_year, episodes, rating
        """;

        return jdbcTemplate.queryForObject(
                sql,
                animeRowMapper,
                anime.getTitle(),
                anime.getGenre(),
                anime.getReleaseYear(),
                anime.getEpisodes(),
                anime.getRating(),
                anime.getId()
        );
    }

}