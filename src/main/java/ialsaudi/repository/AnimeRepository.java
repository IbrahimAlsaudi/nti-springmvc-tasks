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

    public int addAnime(Anime anime) {
        String sql = """
            INSERT INTO animes (title, genre, release_year, episodes, rating)
            VALUES (?, ?, ?, ?, ?)
            """;

        return jdbcTemplate.update(
                sql,
                anime.getTitle(),
                anime.getGenre(),
                anime.getReleaseYear(),
                anime.getEpisodes(),
                anime.getRating()
        );
    }
}