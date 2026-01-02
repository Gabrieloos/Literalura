package com.alura.literalura.service;

import com.alura.literalura.model.Autor;
import com.alura.literalura.model.DadosGutendex;
import com.alura.literalura.model.DadosLivro;
import com.alura.literalura.model.Livro;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class GutendexService {

    private static final String URL = "https://gutendex.com/books/?search=";
    private final RestTemplate restTemplate = new RestTemplate();

    public List<Livro> buscarLivrosPorTitulo(String titulo) {
        DadosGutendex resposta =
                restTemplate.getForObject(URL + titulo, DadosGutendex.class);

        if (resposta == null || resposta.results() == null) {
            return List.of();
        }

        return resposta.results().stream()
                .map(this::converterParaLivro)
                .toList();
    }

    private Livro converterParaLivro(DadosLivro d) {

        Autor autor = null;

        // ⚠️ TRATAMENTO CRÍTICO (resolve seu erro atual)
        if (d.autores() != null && !d.autores().isEmpty()) {
            var autorApi = d.autores().get(0);

            autor = new Autor(
                    autorApi.nome(),
                    autorApi.anoNascimento(),
                    autorApi.anoFalecimento()
            );
        }

        return new Livro(
                d.title(),
                String.join(", ", d.languages()),
                d.download_count(),
                autor
        );
    }
}
