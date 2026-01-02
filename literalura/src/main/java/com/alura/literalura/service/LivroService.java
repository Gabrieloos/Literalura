package com.alura.literalura.service;

import com.alura.literalura.model.Livro;
import com.alura.literalura.repository.LivroRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LivroService {

    private final LivroRepository repository;

    public LivroService(LivroRepository repository) {
        this.repository = repository;
    }


    public void salvar(Livro livro) {
        repository.save(livro);
    }

    public List<Livro> listarTodos() {
        return repository.findAll();
    }

    public List<Livro> listarPorIdioma(String idioma) {
        return repository.findByIdiomasContaining(idioma);
    }
}
