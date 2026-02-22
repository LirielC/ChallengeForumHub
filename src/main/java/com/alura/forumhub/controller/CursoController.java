package com.alura.forumhub.controller;

import com.alura.forumhub.dto.curso.CursoResponseDto;
import com.alura.forumhub.repository.CursoRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/cursos")
@RequiredArgsConstructor
@Tag(name = "Cursos", description = "Endpoints para consulta de cursos disponíveis")
public class CursoController {

    private final CursoRepository cursoRepository;

    @GetMapping
    @Operation(summary = "Listar todos os cursos", description = "Retorna a lista de todos os cursos disponíveis")
    public ResponseEntity<List<CursoResponseDto>> listarTodos() {
        List<CursoResponseDto> cursos = cursoRepository.findAll()
                .stream()
                .map(CursoResponseDto::new)
                .collect(Collectors.toList());
        
        return ResponseEntity.ok(cursos);
    }
}
