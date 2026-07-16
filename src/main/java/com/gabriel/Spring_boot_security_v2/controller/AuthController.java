package com.gabriel.Spring_boot_security_v2.controller;

import com.gabriel.Spring_boot_security_v2.model.Usuario.AuthenticationDTO;
import com.gabriel.Spring_boot_security_v2.service.AuthorizationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {
    @Autowired
    private AuthorizationService authorizationService;

    @Autowired
    private AuthenticationManager authenticationManager;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthenticationDTO dto){
        UsernamePasswordAuthenticationToken UsuarioSenha =  new UsernamePasswordAuthenticationToken(dto.email(),dto.senha());
        authenticationManager auth =
    }
}
