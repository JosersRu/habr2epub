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
    private final FormatterService formatterService;
    private final EpubGeneratorService epubGeneratorService;

    public void generateEpub(GenerateEpubRequest request) {
        SourcePage HtmlPage;
        SourcePage HtmlArticle;
        List<String> ImgUrls;
        Byte[] ImgArticle;
        IDK_CLASS_THERE FinalArticle;
        String GeneratedBook;

        List<Byte[]> Books;

        for (String link : request.getLinks()) {
            HtmlPage = downloaderService.downloadHtml(link, request.getUserAgent());
            HtmlArticle = formatterService.FormattedArticle(HtmlPage); // Оставляем только необходимые блоки + форматируем + формируем список URL для IMG
//            ImgUrls = formatterService.GetImgUrls(HtmlArticle); НЕ НУЖНО
            ImgArticle = downloaderService.downloadImage(ImgUrls); // Заберем поле из HtmlArticle с картинками и выкачаем
//            FinalArticle = formatterService.rebuildArticle(HtmlArticle, ImgArticle); НЕ НУЖНО
            GeneratedBook = epubGeneratorService.bookGenerate(FinalArticle);

            Books.add(GeneratedBook);
        }

        if (request.getLinks().size() > 1){
            ADD TO ZIP;
            return zip books;
        } else {
            return Books;
        }


    }

}