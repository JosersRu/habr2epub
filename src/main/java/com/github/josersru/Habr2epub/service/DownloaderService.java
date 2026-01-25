package com.github.josersru.Habr2epub.service;

import com.github.josersru.Habr2epub.dto.GenerateEpubRequest;
import com.github.josersru.Habr2epub.dto.SourcePage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class DownloaderService {

    private final OkHttpClient okHttpClient;

    public SourcePage downloadHtml(String articleUrl, String userAgent) {
        if (userAgent == null || userAgent.isBlank()) {
            userAgent = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/144.0.0.0 Safari/537.36 Edg/144.0.0.0";
        }

        Request request = new Request.Builder()
                .url(articleUrl)
                .header("User-Agent", userAgent)
                .build();

        SourcePage sp = new SourcePage();

        try (Response response = okHttpClient.newCall(request).execute()) {
            if (response.isSuccessful()) {
                sp.setUrl(articleUrl);
                sp.setHtml(response.body().string());
                return sp;
            }
            else {
                throw new RuntimeException("HTTP " + response.code() + " for " + response.request().url());
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public byte[] downloadImages(List<String> imageUrls) {

        return new byte[0];
    }

}