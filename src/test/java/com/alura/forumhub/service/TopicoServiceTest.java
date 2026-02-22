package com.alura.forumhub.service;

import com.alura.forumhub.domain.curso.Categoria;
import com.alura.forumhub.domain.curso.Curso;
import com.alura.forumhub.domain.topico.Topico;
import com.alura.forumhub.domain.usuario.Usuario;
import com.alura.forumhub.dto.topico.CriarTopicoDto;
import com.alura.forumhub.dto.topico.TopicoResponseDto;
import com.alura.forumhub.exception.BusinessException;
import com.alura.forumhub.repository.TopicoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TopicoServiceTest {

    @Mock
    private TopicoRepository topicoRepository;

    @Mock
    private CursoService cursoService;

    @InjectMocks
    private TopicoService topicoService;

    private Usuario usuario;
    private Curso curso;
    private CriarTopicoDto criarTopicoDto;

    @BeforeEach
    void setUp() {
        usuario = new Usuario("João Silva", "joao@email.com", "senha123");
        usuario.setId(1L);

        curso = new Curso("Spring Boot", Categoria.BACK_END);
        curso.setId(1L);

        criarTopicoDto = new CriarTopicoDto(
                "Dúvida sobre JPA",
                "Como fazer relacionamento Many-to-One?",
                1L
        );
    }

    @Test
    @DisplayName("Deve criar tópico com sucesso")
    void deveCriarTopicoComSucesso() {
        when(topicoRepository.existsByTituloAndMensagem(anyString(), anyString()))
                .thenReturn(false);
        when(cursoService.buscarPorId(1L))
                .thenReturn(curso);
        
        Topico topicoSalvo = new Topico(
                criarTopicoDto.titulo(),
                criarTopicoDto.mensagem(),
                usuario,
                curso
        );
        topicoSalvo.setId(1L);
        
        when(topicoRepository.save(any(Topico.class)))
                .thenReturn(topicoSalvo);

        TopicoResponseDto resultado = topicoService.criar(criarTopicoDto, usuario);

        assertNotNull(resultado);
        assertEquals("Dúvida sobre JPA", resultado.titulo());
        assertEquals("João Silva", resultado.nomeAutor());
        verify(topicoRepository, times(1)).save(any(Topico.class));
    }

    @Test
    @DisplayName("Deve lançar exceção ao criar tópico duplicado")
    void deveLancarExcecaoAoCriarTopicoDuplicado() {
        when(topicoRepository.existsByTituloAndMensagem(anyString(), anyString()))
                .thenReturn(true);

        BusinessException exception = assertThrows(
                BusinessException.class,
                () -> topicoService.criar(criarTopicoDto, usuario)
        );

        assertEquals("Já existe um tópico com este título e mensagem", exception.getMessage());
        verify(topicoRepository, never()).save(any(Topico.class));
    }

    @Test
    @DisplayName("Deve lançar exceção ao criar tópico com curso inexistente")
    void deveLancarExcecaoAoCriarTopicoComCursoInexistente() {
        when(topicoRepository.existsByTituloAndMensagem(anyString(), anyString()))
                .thenReturn(false);
        when(cursoService.buscarPorId(1L))
                .thenThrow(new BusinessException("Curso não encontrado"));

        BusinessException exception = assertThrows(
                BusinessException.class,
                () -> topicoService.criar(criarTopicoDto, usuario)
        );

        assertEquals("Curso não encontrado", exception.getMessage());
        verify(topicoRepository, never()).save(any(Topico.class));
    }
}
