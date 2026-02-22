package com.alura.forumhub.repository;

import com.alura.forumhub.domain.topico.Topico;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TopicoRepository extends JpaRepository<Topico, Long> {
    
    @Query("SELECT t FROM Topico t JOIN FETCH t.autor JOIN FETCH t.curso")
    Page<Topico> findAllWithAutorAndCurso(Pageable pageable);
    
    @Query("SELECT t FROM Topico t JOIN FETCH t.autor JOIN FETCH t.curso WHERE t.id = :id")
    Optional<Topico> findByIdWithAutorAndCurso(Long id);
    
    boolean existsByTituloAndMensagem(String titulo, String mensagem);
}
