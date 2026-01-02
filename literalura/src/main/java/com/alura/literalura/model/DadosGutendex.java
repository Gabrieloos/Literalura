package com.alura.literalura.model;

import java.util.List;

public record DadosGutendex(
        int count,
        List<DadosLivro> results
) {}
