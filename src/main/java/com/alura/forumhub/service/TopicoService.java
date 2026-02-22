package com.alura.forumhub.service;

import com.alura.forumhub.domain.curso.Curso;
import com.alura.forumhub.domain.topico.Topico;
import com.alura.forumhub.domain.usuario.Usuario;
import com.alura.forumhub.dto.topico.AtualizarTopicoDto;
import com.alura.forumhub.dto.topico.CriarTopicoDto;
import com.alura.forumhub.dto.topico.TopicoResponseDto;
import com.alura.forumhub.exception.BusinessException;
import com.alura.forumhub.exception.UnauthorizedException;
import com.alura.forumhub.repository.TopicoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class TopicoService {

    private final TopicoRepository topicoRepository;
    private final CursoService cursoService;

    @Transactional
    public TopicoResponseDto criar(CriarTopicoDto dto, Usuario autor) {
        if (topicoRepository.existsByTituloAndMensagem(dto.titulo(), dto.mensagem())) {
            throw new BusinessException("Já existe um tópico com este título e mensagem");
        }

        Curso curso = cursoService.buscarPorId(dto.cursoId());

        Topico topico = new Topico(
                dto.titulo(),
                dto.mensagem(),
                autor,
                curso
        );

        topico = topicoRepository.save(topico);
        return new TopicoResponseDto(topico);
    }

    @Transactional(readOnly = true)
    public Page<TopicoResponseDto> listarTodos(Pageable pageable) {
        return topicoRepository.findAllWithAutorAndCurso(pageable)
                .map(TopicoResponseDto::new);
    }

    @Transactional(readOnly = true)
    public TopicoResponseDto buscarPorId(Long id) {
        Topico topico = topicoRepository.findByIdWithAutorAndCurso(id)
                .orElseThrow(() -> new BusinessException("Tópico não encontrado"));
        return new TopicoResponseDto(topico);
    }

    @Transactional
    public TopicoResponseDto atualizar(Long id, AtualizarTopicoDto dto, Usuario usuarioAutenticado) {
        Topico topico = topicoRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Tópico não encontrado"));

        if (!topico.getAutor().getId().equals(usuarioAutenticado.getId())) {
            throw new UnauthorizedException("Você não tem permissão para atualizar este tópico");
        }

        topico.setTitulo(dto.titulo());
        topico.setMensagem(dto.mensagem());

        topico = topicoRepository.save(topico);
        return new TopicoResponseDto(topico);
    }

    @Transactional
    public void deletar(Long id, Usuario usuarioAutenticado) {
        Topico topico = topicoRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Tópico não encontrado"));

        if (!topico.getAutor().getId().equals(usuarioAutenticado.getId())) {
            throw new UnauthorizedException("Você não tem permissão para deletar este tópico");
        }

        topicoRepository.delete(topico);
    }
}
