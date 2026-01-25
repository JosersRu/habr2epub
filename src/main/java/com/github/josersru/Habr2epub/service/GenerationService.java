package com.github.josersru.Habr2epub.service;

import com.github.josersru.Habr2epub.dto.GenerateEpubRequest;
import com.github.josersru.Habr2epub.dto.SourcePage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
@Slf4j
public class GenerationService {

    private final DownloaderService downloaderService;
    private final FormatterService formatterService;
    private final EpubGeneratorService epubGeneratorService;

    public void generateEpub(GenerateEpubRequest request) {

        List<Byte[]> Books = List.of();

        for (String link : request.getLinks()) {
            var HtmlPage = downloaderService.downloadHtml(link, request.getUserAgent()); // Получаем исходный str url + str страницу в HTML {url, html}
            var ArticlePage = formatterService.FormattedArticle(HtmlPage); // Парсим HTML оставляя только необходимое, + список изображений в статье {articleHtml, imageUrls}
//            var ImgArticle = downloaderService.downloadImages(ArticlePage.getImageUrls()); // Качаем картинки
//            var GeneratedBook = epubGeneratorService.bookGenerate(FinalArticle); // Генерируем книгу в epub
//
//            Books.add(GeneratedBook);
        }

//        if (request.getLinks().size() > 1){
//            ADD TO ZIP;
//            return zip books;
//        } else {
//            return Books;
//        }
    }
}