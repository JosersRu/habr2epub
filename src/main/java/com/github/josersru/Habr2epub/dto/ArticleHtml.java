package com.github.josersru.Habr2epub.dto;

import lombok.Data;

import java.util.List;

@Data

public class ArticleHtml {
    private String articleHtml;
    private List<String> imageUrls;
}
