package com.auth.Auth.service;

import com.auth.Auth.config.UsuarioClient;
import com.auth.Auth.dto.LoginRequestDTO;
import com.auth.Auth.dto.LoginResponseDTO;
import com.auth.Auth.dto.TokenValidationResponseDTO;
import com.auth.Auth.dto.UsuarioResponseDTO;
import com.auth.Auth.exception.UsuarioNoEncontradoException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService{

    private final JwtService jwtService;
    private final BCryptPasswordEncoder passwordEncoder;
    private final UsuarioClient usuarioClient;

    //Para que le el usuario y su contraseña sin exponer la contraseña hecha en hash en la peticion
    public LoginResponseDTO login (LoginRequestDTO dto){
        UsuarioResponseDTO usuario = usuarioClient.getUsuarioParaAuth(dto.getCorreo());
        if(usuario == null){
            throw new UsuarioNoEncontradoException("Usuario no encontrado con el correo: " + dto.getCorreo());
        }
        if(!passwordEncoder.matches(dto.getContrasena(), usuario.getContrasena())){
            throw new UsuarioNoEncontradoException("Credenciales invalidas");
        }
        String token = jwtService.generarToken(usuario);
        return LoginResponseDTO.builder()
                .token(token)
                .mensaje("Login exitoso")
                .build();
    }

    public TokenValidationResponseDTO validarToken(String token){
        if(!jwtService.validarToken(token)){
            return TokenValidationResponseDTO.builder()
                    .valido(false)
                    .mensaje("Token inválido")
                    .build();
        }
        return TokenValidationResponseDTO.builder()
                .valido(true)
                .mensaje("Token válido")
                .build();
    }

}
