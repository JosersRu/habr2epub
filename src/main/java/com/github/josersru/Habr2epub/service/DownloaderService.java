package com.github.josersru.Habr2epub.service;

import com.github.josersru.Habr2epub.dto.GenerateEpubRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
@Slf4j
public class DownloaderService {

    public void logRequest(GenerateEpubRequest request) {
        for (String link : request.getLinks()) {
            log.info("[link]: {}", link);
        }
        log.info("[zip]: {}", request.isZip());
        log.info("[userAgent]: {}", request.getUserAgent());
    }

    public String downloadHtml(GenerateEpubRequest request) {

    }

    public byte[] downloadBinary(String url) {

    }

}