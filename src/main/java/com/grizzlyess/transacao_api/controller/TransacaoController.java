package com.grizzlyess.transacao_api.controller;

import com.grizzlyess.transacao_api.bussiness.services.TransacaoService;
import com.grizzlyess.transacao_api.controller.dto.TransacaoRequestDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("/transacao")
public class TransacaoController{

    private final TransacaoService transacaoService;

    @PostMapping
    @Operation(description = "Endpoint responsável por adicionar transacoes")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Transacao gravada com sucesso"),
            @ApiResponse(responseCode = "422", description = "Campos não atendem os requisito da transacao"),
            @ApiResponse(responseCode = "400", description = "Erro de requisição"),
            @ApiResponse(responseCode = "500", description = "Erro de Servidor")

    })
    public ResponseEntity<Void> adicionarTransacao(@RequestBody TransacaoRequestDTO dto){

        transacaoService.adicionarTransacoes(dto);

        return ResponseEntity.status(HttpStatus.CREATED).build();

    }


    @DeleteMapping
    @PostMapping
    @Operation(description = "Endpoint responsável por deletar todas as transacoes")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Transacoes deletadas com sucesso"),
            @ApiResponse(responseCode = "400", description = "Erro de requisição"),
            @ApiResponse(responseCode = "500", description = "Erro de Servidor")

    })
    public ResponseEntity<Void> deletarTransacao(){
        transacaoService.limparTransacoes();
        return ResponseEntity.ok().build();
    }
}
