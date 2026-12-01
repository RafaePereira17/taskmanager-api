package com.rafa.tarefa.controller;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.rafa.tarefa.dtos.TarefaRequest;
import com.rafa.tarefa.dtos.TarefaResponse;
import com.rafa.tarefa.service.TarefaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/tarefas")
public class TarefaController {
    private TarefaService service;
    public TarefaController (TarefaService service){
        this.service=service;
    }
    @Operation (summary = "Criar tarefas",description = "Permite que o usuário autenticado cadastre uma nova tarefa.")
    @ApiResponses ({ 
    @ApiResponse (responseCode = "201",description = "Tarefa criada com sucesso"),
    @ApiResponse (responseCode = "401",description = "Usuario nao autenticado")
    })
    @PostMapping
    public ResponseEntity <TarefaResponse> salvar (@Valid @RequestBody TarefaRequest dto){
        TarefaResponse salvo = service.salvar(dto);
        return ResponseEntity.status(201).body(salvo);
    }
    @Operation(summary = "Listar tarefas",description = "Retorna as tarefas pertencentes ao usuario autenticado")
    @ApiResponses({
        @ApiResponse (responseCode = "200",description = "Tarefas encontradas"),
        @ApiResponse (responseCode = "404",description = "Nenhuma tarefa encontrada")
    })
    @GetMapping
    public ResponseEntity<Page<TarefaResponse>> listar (Pageable pageable){
        return ResponseEntity.ok(service.listar(pageable));
    }
    @Operation (summary = "Buscar tarefa por ID",description = "Permite que o usuario autenticado busque uma tarefa por ID")
    @ApiResponses ({
        @ApiResponse (responseCode = "200",description = "Tarefa Encontra com sucesso"),
        @ApiResponse (responseCode = "404",description = "Nenhuma tarefa encontrada")
    })
    @GetMapping("/{id}")
    public ResponseEntity<TarefaResponse> buscar (@PathVariable Long id){
        return ResponseEntity.ok(service.buscarPorId(id));
    }
    @Operation (summary = "Atualizar tarefa por ID",description = "Permite o usuario autenticado atualizar sua tarefa por ID")
    @ApiResponses ({
        @ApiResponse (responseCode = "200",description = "Atualizada com sucesso"),
        @ApiResponse (responseCode = "404",description = "Nenhuma tarefa encontrada"),
        @ApiResponse (responseCode = "400",description = "Dados Invalidos")
    })
    @PutMapping("/{id}")
    public ResponseEntity<TarefaResponse> atualizar (@PathVariable Long id, @Valid @RequestBody TarefaRequest dto){
        return ResponseEntity.ok(service.atualizar(id, dto));
    }
    @Operation (summary = "Deletar tarefa por ID",description = "Permite o usuario autenticado remover tarefas por ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> remover (@PathVariable Long id){
        service.remover(id);
        return ResponseEntity.noContent().build();
    }

    
}
