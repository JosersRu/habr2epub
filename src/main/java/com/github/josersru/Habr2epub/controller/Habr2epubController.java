package com.github.josersru.Habr2epub.controller;

import com.github.josersru.Habr2epub.dto.GenerateEpubRequest;
import com.github.josersru.Habr2epub.service.DownloaderService;
import com.github.josersru.Habr2epub.service.GenerationService;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import org.springframework.web.bind.annotation.*;

@CrossOrigin
@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@Slf4j

public class Habr2epubController {

    private final GenerationService generationService;

    @PostMapping("/generate/epub")
    public String generateEpub(@RequestBody GenerateEpubRequest request) {
        generationService.generateEpub(request);
        return "OK";
    }
}
