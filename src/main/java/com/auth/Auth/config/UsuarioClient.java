package com.auth.Auth.config;

import com.auth.Auth.dto.UsuarioResponseDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "ms-usuarios")
public interface UsuarioClient{
    /**
     * Obtiene los datos públicos de un usuario por correo.
     * Retorna ClienteResponseDTO sin contraseña — uso general.
     */
    @GetMapping("/api/usuarios/correo/{correo}")
    UsuarioResponseDTO getUsuarioByCorreo(@PathVariable String correo);

    /**
     * Obtiene los datos de autenticación de un usuario por correo.
     * Retorna UsuarioAuthDTO con contraseña hasheada — uso exclusivo del login.
     * IMPORTANTE: Este método llama al endpoint interno de ms-usuarios
     * que incluye la contraseña hasheada. No usar para otros propósitos
     * que no sean validación de credenciales en el proceso de login.
     */
    @GetMapping("/api/usuarios/interno/auth/{correo}")
    UsuarioResponseDTO getUsuarioParaAuth(@PathVariable String correo);
}
