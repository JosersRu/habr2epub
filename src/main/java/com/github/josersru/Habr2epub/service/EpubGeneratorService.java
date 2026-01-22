package com.github.josersru.Habr2epub.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.github.josersru.Habr2epub.service.repositories.EpubGeneratorRepository;

@Service
@Transactional
@RequiredArgsConstructor
@Slf4j
public class EpubGeneratorService {
    private final EpubGeneratorRepository epubGeneratorRepository;


    private static Map epubGenerators = new HashMap<>();

    private static Long index = 2L;

    static {
        EpubGenerator epubGenerator01 = new EpubGenerator(1L, "epubGenerator1");
        EpubGenerator epubGenerator02 = new EpubGenerator(2L, "epubGenerator2");
        epubGenerators.put(1L, epubGenerator01);
        epubGenerators.put(2L, epubGenerator02);
    }

    ;

    public static List<EpubGenerator> getAllEpubGenerators() {
        return new ArrayList<>(epubGenerators.values());
    }

    public static EpubGenerator getEpubGeneratorDetails(Long epubGeneratorId) {
        return epubGenerators.get(epubGeneratorId);
    }

    public static EpubGenerator addEpubGenerator(EpubGenerator epubGenerator) {
        index += 1;
        epubGenerator.setId(index);
        epubGenerators.put(index, epubGenerator);
        return epubGenerator;
    }

    public static EpubGenerator updateEpubGenerator(Long epubGeneratorId, EpubGenerator epubGenerator) {
        epubGenerator.setId(epubGeneratorId);
        epubGenerators.put(epubGeneratorId, epubGenerator);
        return epubGenerator;
    }

    public static EpubGenerator deleteEpubGenerator(Long epubGeneratorId) {
        return epubGenerators.remove(epubGeneratorId);
    }

}