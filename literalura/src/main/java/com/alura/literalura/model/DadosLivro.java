package com.alura.literalura.model;

import java.util.List;

public record DadosLivro(
        String title,
        List<String> languages,
        int download_count,
        List<DadosAutor> autores
) {}
