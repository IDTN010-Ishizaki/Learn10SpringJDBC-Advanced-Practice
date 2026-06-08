// うまくいかないので凍結...

// package com.example.demo.components;

// import java.util.HashSet;
// import java.util.Random;
// import java.util.Set;

// import org.springframework.boot.CommandLineRunner;
// import org.springframework.stereotype.Component;

// import com.example.demo.entity.Movie;
// import com.example.demo.entity.Review;
// import com.example.demo.entity.Review.ReviewBuilder;
// import com.example.demo.repository.MovieRepository;
// import com.example.demo.repository.ReviewRepository;

// import net.datafaker.Faker;
// import net.datafaker.providers.base.Book;
// import net.datafaker.providers.entertainment.StarWars;

// @Component
// public class FakeDataInjector implements CommandLineRunner {

// private MovieRepository movieRepository;
// private ReviewRepository reviewRepository;

// public FakeDataInjector(MovieRepository movieRepository, ReviewRepository
// reviewRepository) {
// this.movieRepository = movieRepository;
// this.reviewRepository = reviewRepository;
// }

// @Override
// public void run(String... args) throws Exception {
// Faker faker = new Faker();
// Random random = new Random();

// int movieNum = random.nextInt(20, 1000);

// for (int i = 1; i < movieNum; i++) {
// Book book = faker.book();
// int year = random.nextInt(1920, 2020);
// Movie movie = new Movie(null, book.title(), year, book.author());
// movieRepository.save(movie);
// }

// int reviewNum = random.nextInt(100, 1000);

// for (int i = 1; i <= reviewNum; i++) {
// ReviewBuilder builder = Review.builder();

// builder.movieId(random.nextLong(1, movieNum))
// .rating(random.nextInt(60) % 5.0);

// if (random.nextBoolean()) {
// StarWars starWars = faker.starWars();

// if (random.nextBoolean()) {
// builder.reviewer(starWars.character());
// }

// builder.comment(starWars.quotes());
// }

// reviewRepository.save(builder.build());
// }
// }

// }
