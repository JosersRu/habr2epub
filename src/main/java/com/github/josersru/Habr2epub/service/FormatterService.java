package com.github.josersru.Habr2epub.service;

import com.github.josersru.Habr2epub.dto.ArticleHtml;
import com.github.josersru.Habr2epub.dto.SourcePage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import org.jsoup.nodes.Document;
import org.springframework.stereotype.Service;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class FormatterService {

    // Получаем SourcePage {url, html} -
    // Возвращаем отформатированный HTML (Оставив только статью + удаление плашки SourceCraft
    // + Список url изображений используемых в статье.
    public ArticleHtml FormattedArticle(SourcePage HtmlPage) {
        String html = HtmlPage.getHtml();
        Document doc = (Document) Jsoup.parse(html);
        String articleHtml = "";
        List<String> imageUrls = new ArrayList<>();
        ArticleHtml result = new ArticleHtml();

        Elements content = doc.getElementsByClass("tm-article-presenter__body"); // Получаем HTML статьи

        Elements imgs = content.select("img[src]"); // Получаем элементы урлы изображений

        if (!imgs.isEmpty()) {
            for (Element img : imgs) {
                img.toString().add(imageUrls);
            }
        }



        result.setArticleHtml(String.valueOf(content));
        result.setImageUrls(imageUrls);

        return result;
    }

}