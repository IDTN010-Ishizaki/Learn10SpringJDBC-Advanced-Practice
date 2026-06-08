package com.example.demo.entity;

import java.util.List;
import java.util.OptionalDouble;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class MovieDetail {
    private Movie movie;
    private List<Review> reviews;

    private OptionalDouble metaScore;
    private Long reviewCount;
}
