package com.gabriel.Spring_boot_security_v2.controller;

import com.gabriel.Spring_boot_security_v2.model.Usuario.AuthenticationDTO;
import com.gabriel.Spring_boot_security_v2.model.Usuario.LoginResponseDTO;
import com.gabriel.Spring_boot_security_v2.model.Usuario.RegistarDTO;
import com.gabriel.Spring_boot_security_v2.model.Usuario.Usuario;
import com.gabriel.Spring_boot_security_v2.repository.UsuarioRepository;
import com.gabriel.Spring_boot_security_v2.security.TokenService;
import com.gabriel.Spring_boot_security_v2.service.AuthorizationService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {
    @Autowired
    private UsuarioRepository repository;

    @Autowired
    private AuthorizationService authorizationService;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private TokenService tokenService;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthenticationDTO dto){
        var usuarioEmailSenha =  new UsernamePasswordAuthenticationToken(dto.email(),dto.senha());
        var auth = this.authenticationManager.authenticate(usuarioEmailSenha);
        var token = tokenService.gerarToken((Usuario) auth.getPrincipal());

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(new LoginResponseDTO(token));
    }

    @PostMapping("/registrar")
    public ResponseEntity postRegistar (@RequestBody @Valid RegistarDTO dto){
        if(this.repository.findByEmail(dto.email()) != null){
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("Ja existe!!");
        }
        String senhaCriptografada = new BCryptPasswordEncoder().encode(dto.senha());
        Usuario novoUsuario = new Usuario(dto.email(), senhaCriptografada, dto.role());

        this.repository.save(novoUsuario);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body("feito pai");

    }
}
