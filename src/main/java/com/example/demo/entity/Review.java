package com.example.demo.entity;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class Review {
    private Long id;
    private Long movieId;
    private Double rating;
    private String comment;
    private String reviewer;
}
