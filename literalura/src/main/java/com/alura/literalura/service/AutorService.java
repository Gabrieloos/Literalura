package com.alura.literalura.service;

import com.alura.literalura.model.Autor;
import com.alura.literalura.repository.AutorRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AutorService {

    private final AutorRepository repository;

    public AutorService(AutorRepository repository) {
        this.repository = repository;
    }

    public List<Autor> listarAutoresVivosNoAno(int ano) {
        List<Autor> autores = new ArrayList<>();

        autores.addAll(
                repository.findByAnoNascimentoLessThanEqualAndAnoFalecimentoGreaterThanEqual(ano, ano)
        );

        autores.addAll(
                repository.findByAnoNascimentoLessThanEqualAndAnoFalecimentoIsNull(ano)
        );

        return autores;
    }
}

