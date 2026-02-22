package com.alura.forumhub.dto.topico;

import jakarta.validation.constraints.NotBlank;

public record AtualizarTopicoDto(
        
        @NotBlank(message = "Título é obrigatório")
        String titulo,
        
        @NotBlank(message = "Mensagem é obrigatória")
        String mensagem
) {}
