package com.alura.forumhub.dto.curso;

import com.alura.forumhub.domain.curso.Categoria;
import com.alura.forumhub.domain.curso.Curso;

public record CursoResponseDto(
        Long id,
        String nome,
        Categoria categoria
) {
    public CursoResponseDto(Curso curso) {
        this(curso.getId(), curso.getNome(), curso.getCategoria());
    }
}
