package com.bt01.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class Movie {
    private String movieId;
    private String title;
    private String genre;
    private double rating;
}
