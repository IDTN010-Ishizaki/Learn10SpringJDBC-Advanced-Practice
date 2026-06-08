package com.example.demo.repository;

import java.sql.PreparedStatement;
import java.util.List;
import java.util.Optional;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.Movie;

@Repository
public class MovieRepository {
    private JdbcTemplate template;

    private RowMapper<Movie> movieMapper = (rs, rowNum) -> new Movie(
            rs.getLong("id"),
            rs.getString("title"),
            rs.getInt("releaseyear"),
            rs.getString("director"));

    public MovieRepository(JdbcTemplate template) {
        this.template = template;
    }

    public Optional<Movie> findById(long id) {
        final String sql = "SELECT id, title, releaseyear, director FROM movies WHERE id=?";

        return template.query(sql, movieMapper, id).stream().findFirst();
    }

    public List<Movie> findAll() {
        final String sql = "SELECT id, title, releaseyear, director FROM movies";
        return template.query(sql, movieMapper);
    }

    public Movie save(Movie movie) {

        KeyHolder keyHolder = new GeneratedKeyHolder();
        template.update(connection -> {
            PreparedStatement statement = connection
                    .prepareStatement("INSERT INTO movies (title, releaseyear , director) VALUES (?, ?, ?);");

            statement.setString(1, movie.getTitle());
            statement.setInt(2, movie.getReleaseYear());
            statement.setString(3, movie.getDirector());

            return statement;
        }, keyHolder);

        Optional<Number> generatedKey = Optional.of(keyHolder.getKey());

        generatedKey.ifPresent(id -> movie.setId(id.longValue()));

        return movie;
    }

    public List<Movie> searchByTitle(String title) {
        final String sql = "SELECT * FROM movies WHERE title LIKE ?||'%'";
        return template.query(sql, movieMapper, title);
    }
}
