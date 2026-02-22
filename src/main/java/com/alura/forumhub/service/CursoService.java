package com.alura.forumhub.service;

import com.alura.forumhub.domain.curso.Curso;
import com.alura.forumhub.exception.BusinessException;
import com.alura.forumhub.repository.CursoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CursoService {

    private final CursoRepository cursoRepository;

    public Curso buscarPorId(Long id) {
        return cursoRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Curso não encontrado"));
    }

    public Curso buscarPorNome(String nome) {
        return cursoRepository.findByNome(nome)
                .orElseThrow(() -> new BusinessException("Curso não encontrado"));
    }
}
