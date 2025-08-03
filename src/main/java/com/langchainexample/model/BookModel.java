package com.langchainexample.model;

import lombok.Data;

import java.time.LocalDate;

@Data
public class BookModel {
    private Integer id;
    private String title;
    private String description;
    private String genre;
    private LocalDate dateOfPublication;
    private String author;
}
