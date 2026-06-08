package com.example.demo.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.ReviewEntry;
import com.example.demo.entity.Movie;
import com.example.demo.entity.MovieDetail;
import com.example.demo.entity.Review;
import com.example.demo.service.MovieReviewService;

@RestController
@RequestMapping("/movies")
public class MoviesController {

    private final MovieReviewService movieReviewService;

    public MoviesController(MovieReviewService movieReviewService) {
        this.movieReviewService = movieReviewService;
    }

    @GetMapping
    public List<Movie> findAll() {
        return movieReviewService.findAllMovies();
    }

    @GetMapping("/{id}")
    public MovieDetail findMovieDetail(@PathVariable long id) {
        return movieReviewService.findMovieDetail(id);
    }

    @PostMapping("/{id}/reviews")
    @ResponseStatus(HttpStatus.CREATED)
    public Review postReview(@PathVariable long id, @ModelAttribute ReviewEntry entry) {
        return movieReviewService.postReview(id, entry);
    }

    @GetMapping("/search")
    public List<Movie> searchMovieByTitle(@RequestParam String title) {
        return movieReviewService.searchMovies(title);
    }
}
