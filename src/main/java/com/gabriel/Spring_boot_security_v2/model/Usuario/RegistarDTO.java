package com.gabriel.Spring_boot_security_v2.model.Usuario;

public record RegistarDTO(String email, String senha, UsuarioRole role) {
}
