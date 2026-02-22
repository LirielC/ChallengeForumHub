package com.alura.forumhub.dto.usuario;

import com.alura.forumhub.domain.usuario.Usuario;

public record UsuarioResponseDto(
        Long id,
        String nome,
        String email
) {
    public UsuarioResponseDto(Usuario usuario) {
        this(usuario.getId(), usuario.getNome(), usuario.getEmail());
    }
}
