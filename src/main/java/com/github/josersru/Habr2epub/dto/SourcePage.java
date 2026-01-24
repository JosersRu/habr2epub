package com.github.josersru.Habr2epub.dto;

import lombok.Data;

import java.util.List;

@Data

public class SourcePage {
    private String url;
    private String html;
    private String finalUrl;
    private String contentType;
}
