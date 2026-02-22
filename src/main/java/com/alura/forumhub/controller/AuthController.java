package com.alura.forumhub.controller;

import com.alura.forumhub.domain.usuario.Usuario;
import com.alura.forumhub.dto.autenticacao.LoginDto;
import com.alura.forumhub.dto.autenticacao.TokenDto;
import com.alura.forumhub.dto.usuario.CadastroUsuarioDto;
import com.alura.forumhub.dto.usuario.UsuarioResponseDto;
import com.alura.forumhub.security.TokenService;
import com.alura.forumhub.service.UsuarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@Tag(name = "Autenticação", description = "Endpoints para autenticação e cadastro de usuários")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final TokenService tokenService;
    private final UsuarioService usuarioService;

    @PostMapping("/login")
    @Operation(summary = "Realizar login", description = "Autentica um usuário e retorna um token JWT")
    public ResponseEntity<TokenDto> login(@RequestBody @Valid LoginDto dto) {
        UsernamePasswordAuthenticationToken authToken = 
                new UsernamePasswordAuthenticationToken(dto.email(), dto.senha());
        
        Authentication authentication = authenticationManager.authenticate(authToken);
        
        Usuario usuario = (Usuario) authentication.getPrincipal();
        String token = tokenService.gerarToken(usuario);
        
        return ResponseEntity.ok(new TokenDto(token));
    }

    @PostMapping("/cadastro")
    @Operation(summary = "Cadastrar novo usuário", description = "Registra um novo usuário no sistema")
    public ResponseEntity<UsuarioResponseDto> cadastrar(@RequestBody @Valid CadastroUsuarioDto dto) {
        UsuarioResponseDto usuario = usuarioService.cadastrar(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(usuario);
    }
}
