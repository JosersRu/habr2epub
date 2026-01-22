package com.github.josersru.Habr2epub.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.github.josersru.Habr2epub.service.repositories.GenerationRepository;

@Service
@Transactional
@RequiredArgsConstructor
@Slf4j
public class GenerationService {
    private final GenerationRepository generationRepository;


    private static Map generations = new HashMap<>();

    private static Long index = 2L;

    static {
        Generation generation01 = new Generation(1L, "generation1");
        Generation generation02 = new Generation(2L, "generation2");
        generations.put(1L, generation01);
        generations.put(2L, generation02);
    }

    ;

    public static List<Generation> getAllGenerations() {
        return new ArrayList<>(generations.values());
    }

    public static Generation getGenerationDetails(Long generationId) {
        return generations.get(generationId);
    }

    public static Generation addGeneration(Generation generation) {
        index += 1;
        generation.setId(index);
        generations.put(index, generation);
        return generation;
    }

    public static Generation updateGeneration(Long generationId, Generation generation) {
        generation.setId(generationId);
        generations.put(generationId, generation);
        return generation;
    }

    public static Generation deleteGeneration(Long generationId) {
        return generations.remove(generationId);
    }

}