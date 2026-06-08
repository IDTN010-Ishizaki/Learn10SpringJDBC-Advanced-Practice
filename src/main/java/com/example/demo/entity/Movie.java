package com.example.demo.entity;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data()
@AllArgsConstructor
public class Movie {
    private Long id;
    private String title;
    private Integer releaseYear;
    private String director;

    @Override
    public boolean equals(Object obj) {
        return obj instanceof Movie other && id.equals(other.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}
