package com.example.demo.service;

import java.util.List;
import java.util.OptionalDouble;

import org.springframework.stereotype.Service;

import com.example.demo.dto.ReviewEntry;
import com.example.demo.entity.Movie;
import com.example.demo.entity.MovieDetail;
import com.example.demo.entity.Review;
import com.example.demo.exception.MovieNotFoundException;
import com.example.demo.repository.MovieRepository;
import com.example.demo.repository.ReviewRepository;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class MovieReviewService {
    private MovieRepository movieRepository;
    private ReviewRepository reviewRepository;

    public MovieReviewService(MovieRepository movieRepository, ReviewRepository reviewRepository) {
        this.movieRepository = movieRepository;
        this.reviewRepository = reviewRepository;
    }

    public List<Movie> findAllMovies() {
        return movieRepository.findAll();
    }

    public List<Movie> searchMovies(String title) {
        return movieRepository.searchByTitle(title);
    }

    public MovieDetail findMovieDetail(long movieId) {
        Movie movie = movieRepository.findById(movieId).orElseThrow(() -> new MovieNotFoundException(movieId));
        List<Review> reviews = reviewRepository.findByMovieId(movie.getId());

        OptionalDouble score = reviews.stream().mapToDouble(r -> r.getRating()).average();
        Long count = reviews.stream().mapToDouble(r -> r.getRating()).count();

        return new MovieDetail(movie, reviews, score, count);
    }

    // @Transactional
    public Review postReview(long searchId, ReviewEntry entry) {
        System.out.println(searchId);
        Movie movie = movieRepository.findById(searchId).orElseThrow(() -> new MovieNotFoundException(searchId));

        Review review = new Review();

        review.setMovieId(movie.getId());
        review.setRating(entry.getRating());

        entry.getReviewer().ifPresent(reviewer -> review.setReviewer(reviewer));
        entry.getComment().ifPresent(comment -> review.setComment(comment));

        return reviewRepository.save(review);
    }

}
