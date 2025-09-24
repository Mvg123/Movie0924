package com.du.movie0924.domain;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class Review {
    private Long id;
    private String title;
    private LocalDateTime watchedDate;
    private int rating;
    private String review;
}
