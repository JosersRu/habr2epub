package com.github.josersru.Habr2epub.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.github.josersru.Habr2epub.service.repositories.FormatterRepository;

@Service
@Transactional
@RequiredArgsConstructor
@Slf4j
public class FormatterService {
    private final FormatterRepository formatterRepository;


    private static Map formatters = new HashMap<>();

    private static Long index = 2L;

    static {
        Formatter formatter01 = new Formatter(1L, "formatter1");
        Formatter formatter02 = new Formatter(2L, "formatter2");
        formatters.put(1L, formatter01);
        formatters.put(2L, formatter02);
    }

    ;

    public static List<Formatter> getAllFormatters() {
        return new ArrayList<>(formatters.values());
    }

    public static Formatter getFormatterDetails(Long formatterId) {
        return formatters.get(formatterId);
    }

    public static Formatter addFormatter(Formatter formatter) {
        index += 1;
        formatter.setId(index);
        formatters.put(index, formatter);
        return formatter;
    }

    public static Formatter updateFormatter(Long formatterId, Formatter formatter) {
        formatter.setId(formatterId);
        formatters.put(formatterId, formatter);
        return formatter;
    }

    public static Formatter deleteFormatter(Long formatterId) {
        return formatters.remove(formatterId);
    }

}