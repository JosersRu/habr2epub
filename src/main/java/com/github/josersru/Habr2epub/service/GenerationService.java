package com.github.josersru.Habr2epub.service;

import com.github.josersru.Habr2epub.dto.GenerateEpubRequest;
import com.github.josersru.Habr2epub.dto.SourcePage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
@Slf4j
public class GenerationService {

    private final DownloaderService downloaderService;

    public void generateEpub(GenerateEpubRequest request) {
        String result = "";

        for (String link : request.getLinks()) {
            downloaderService.downloadHtml(link, request.getUserAgent());
            log.info("Link: {}", link);
            log.info("User-Agent: {}", request.getUserAgent());
            log.info("Content: {}", downloaderService.downloadHtml(link, request.getUserAgent()));
        }
    }

}