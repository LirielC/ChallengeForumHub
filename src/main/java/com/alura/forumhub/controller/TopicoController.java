package com.alura.forumhub.controller;

import com.alura.forumhub.domain.usuario.Usuario;
import com.alura.forumhub.dto.topico.AtualizarTopicoDto;
import com.alura.forumhub.dto.topico.CriarTopicoDto;
import com.alura.forumhub.dto.topico.TopicoResponseDto;
import com.alura.forumhub.service.TopicoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/topicos")
@RequiredArgsConstructor
@Tag(name = "Tópicos", description = "Endpoints para gerenciamento de tópicos do fórum")
public class TopicoController {

    private final TopicoService topicoService;

    @PostMapping
    @SecurityRequirement(name = "bearer-key")
    @Operation(summary = "Criar novo tópico", description = "Cria um novo tópico no fórum (requer autenticação)")
    public ResponseEntity<TopicoResponseDto> criar(
            @RequestBody @Valid CriarTopicoDto dto,
            @AuthenticationPrincipal Usuario autor) {
        
        TopicoResponseDto topico = topicoService.criar(dto, autor);
        return ResponseEntity.status(HttpStatus.CREATED).body(topico);
    }

    @GetMapping
    @Operation(summary = "Listar todos os tópicos", description = "Lista todos os tópicos com paginação")
    public ResponseEntity<Page<TopicoResponseDto>> listarTodos(
            @PageableDefault(size = 10, sort = "dataCriacao", direction = Sort.Direction.DESC) Pageable pageable) {
        
        Page<TopicoResponseDto> topicos = topicoService.listarTodos(pageable);
        return ResponseEntity.ok(topicos);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar tópico por ID", description = "Retorna os detalhes de um tópico específico")
    public ResponseEntity<TopicoResponseDto> buscarPorId(@PathVariable Long id) {
        TopicoResponseDto topico = topicoService.buscarPorId(id);
        return ResponseEntity.ok(topico);
    }

    @PutMapping("/{id}")
    @SecurityRequirement(name = "bearer-key")
    @Operation(summary = "Atualizar tópico", description = "Atualiza um tópico existente (apenas o autor pode atualizar)")
    public ResponseEntity<TopicoResponseDto> atualizar(
            @PathVariable Long id,
            @RequestBody @Valid AtualizarTopicoDto dto,
            @AuthenticationPrincipal Usuario usuarioAutenticado) {
        
        TopicoResponseDto topico = topicoService.atualizar(id, dto, usuarioAutenticado);
        return ResponseEntity.ok(topico);
    }

    @DeleteMapping("/{id}")
    @SecurityRequirement(name = "bearer-key")
    @Operation(summary = "Deletar tópico", description = "Remove um tópico do fórum (apenas o autor pode deletar)")
    public ResponseEntity<Void> deletar(
            @PathVariable Long id,
            @AuthenticationPrincipal Usuario usuarioAutenticado) {
        
        topicoService.deletar(id, usuarioAutenticado);
        return ResponseEntity.noContent().build();
    }
}
