package com.auth.Auth.client;

import com.auth.Auth.dto.UsuarioResponseDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "ms-usuarios")
public interface UsuarioClient{
    @GetMapping("/api/usuarios/correo/{correo}")
    UsuarioResponseDTO getUsuarioByCorreo(@PathVariable String correo);
}
