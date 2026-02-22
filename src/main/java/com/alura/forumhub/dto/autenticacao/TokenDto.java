package com.alura.forumhub.dto.autenticacao;

public record TokenDto(
        String token,
        String tipo
) {
    public TokenDto(String token) {
        this(token, "Bearer");
    }
}
