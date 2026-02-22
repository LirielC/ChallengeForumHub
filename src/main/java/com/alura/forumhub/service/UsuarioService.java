package com.alura.forumhub.service;

import com.alura.forumhub.domain.usuario.Usuario;
import com.alura.forumhub.dto.usuario.CadastroUsuarioDto;
import com.alura.forumhub.dto.usuario.UsuarioResponseDto;
import com.alura.forumhub.exception.BusinessException;
import com.alura.forumhub.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public UsuarioResponseDto cadastrar(CadastroUsuarioDto dto) {
        if (usuarioRepository.existsByEmail(dto.email())) {
            throw new BusinessException("Email já cadastrado");
        }

        String senhaCriptografada = passwordEncoder.encode(dto.senha());
        
        Usuario usuario = new Usuario(
                dto.nome(),
                dto.email(),
                senhaCriptografada
        );

        usuario = usuarioRepository.save(usuario);
        return new UsuarioResponseDto(usuario);
    }

    public Usuario buscarPorEmail(String email) {
        return usuarioRepository.findByEmailAndAtivoTrue(email)
                .orElseThrow(() -> new BusinessException("Usuário não encontrado"));
    }
}
