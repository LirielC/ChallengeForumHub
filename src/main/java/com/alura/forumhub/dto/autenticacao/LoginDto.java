package com.alura.forumhub.dto.autenticacao;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record LoginDto(
        
        @NotBlank(message = "Email é obrigatório")
        @Email(message = "Email inválido")
        String email,
        
        @NotBlank(message = "Senha é obrigatória")
        String senha
) {}
