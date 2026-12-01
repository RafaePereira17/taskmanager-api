package com.rafa.tarefa.controller;
import com.rafa.tarefa.dtos.LoginRequest;
import com.rafa.tarefa.dtos.LoginResponse;
import com.rafa.tarefa.dtos.UsuarioRequest;
import com.rafa.tarefa.dtos.UsuarioResponse;
import com.rafa.tarefa.service.UsuarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {
    private final UsuarioService service;
    public UsuarioController(UsuarioService service){
        this.service=service;
    }
    @Operation (summary = "Cadastrar usuario",description = "Permite o usuario a fazer seu cadastro ")
    @ApiResponses ({
        @ApiResponse (responseCode = "201",description = "Cadastro realizado com sucesso"),
        @ApiResponse (responseCode = "400",description = "Dados Invalidos")
    })
    @PostMapping
    public ResponseEntity<UsuarioResponse> salvar (@Valid @RequestBody UsuarioRequest dto){
        UsuarioResponse usuario = service.salvar(dto);
        return ResponseEntity.status(201).body(usuario);
    }
    @Operation (summary = "Login",description = "Permite o usuario ja cadastrado realizar o login")
    @ApiResponses ({
        @ApiResponse (responseCode = "200",description = "Login realizado com sucesso"),
        @ApiResponse (responseCode = "401",description = "usuario nao autenticado"),
        @ApiResponse (responseCode = "400",description = "Dados Invalidos")
    })
    @PostMapping("/login")
    public ResponseEntity <LoginResponse> login (@Valid @RequestBody LoginRequest dto){
        return ResponseEntity.ok(service.login(dto));
    }
}
