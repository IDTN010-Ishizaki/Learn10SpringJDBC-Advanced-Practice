package com.example.demo.repository;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;

import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.Review;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Repository
public class ReviewRepository {

    private JdbcTemplate template;

    private RowMapper<Review> reviewMapper = new BeanPropertyRowMapper<>(Review.class);

    public ReviewRepository(JdbcTemplate template) {
        this.template = template;
    }

    public List<Review> findByMovieId(Long id) {
        final String sql = "SELECT * FROM reviews WHERE movie_id = ?;";

        return template.query(sql, reviewMapper, id);
    }

    public Review save(Review review) {
        KeyHolder keyHolder = new GeneratedKeyHolder();

        template.update(connection -> {
            String sql = "INSERT INTO reviews (movie_id, rating , comment, reviewer) VALUES (?, ?, ?, ?);";

            PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

            log.info("rating: " + review.getRating());
            statement.setLong(1, review.getMovieId());
            statement.setDouble(2, review.getRating());
            statement.setString(3, review.getComment());
            statement.setString(4, review.getReviewer());

            return statement;
        }, keyHolder);

        Number generatedKey = keyHolder.getKey();

        if (generatedKey != null) {
            review.setId(generatedKey.longValue());
        }

        return review;
    }
}
