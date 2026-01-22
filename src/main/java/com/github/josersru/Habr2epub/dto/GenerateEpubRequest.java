package com.github.josersru.Habr2epub.dto;

import lombok.Data;

import java.util.List;

@Data

public class GenerateEpubRequest {
    private List<String> links;
    private boolean zip;
    private String userAgent;
}
