package com.example.demo.dto;

import java.util.Optional;

import org.hibernate.validator.constraints.Range;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.Value;

@Value
public class ReviewEntry {
    @Min(0)
    @Max(5)
    private double rating;

    @Range(max = 8000, message = "レビューは8000文字以内にしてください")
    private Optional<String> comment;

    @Range(max = 100, message = "名前は100文字以内にしてください")
    private Optional<String> reviewer;
}
