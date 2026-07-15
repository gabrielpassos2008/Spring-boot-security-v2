package com.gabriel.Spring_boot_security_v2.model.Usuario;

public enum UsuarioRole {
    ADMIN("admin"),
    USUARIO("usuario");

    private String role;

    UsuarioRole(String role){
        this.role= role;
    }

    public String getRole() {
        return role;
    }
}
