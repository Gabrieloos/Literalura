package com.alura.literalura.repository;

import com.alura.literalura.model.Autor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AutorRepository extends JpaRepository<Autor, Long> {

    List<Autor> findByAnoNascimentoLessThanEqualAndAnoFalecimentoGreaterThanEqual(
            Integer nascimento, Integer falecimento
    );

    List<Autor> findByAnoNascimentoLessThanEqualAndAnoFalecimentoIsNull(Integer nascimento);
}
