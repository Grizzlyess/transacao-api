package com.grizzlyess.transacao_api.controller;

import com.grizzlyess.transacao_api.bussiness.services.EstatisticasService;
import com.grizzlyess.transacao_api.controller.dto.EstatisticasResponseDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/estatistica")
public class EstatisticasController {

    private EstatisticasService estatisticasService;


    @GetMapping
    @Operation(description = "Endpoint responsável por buscar estatisticas de transacoes")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "bBusca efetuada com sucesso"),
            @ApiResponse(responseCode = "400", description = "Erro na busca de estatisticas"),
            @ApiResponse(responseCode = "500", description = "Erro de Servidor")

    })
    public ResponseEntity<EstatisticasResponseDTO> buscarEstatisticas(
            @RequestParam(value = "intevaloBusca", required = false, defaultValue = "60") Integer intervaloBusca){
                return ResponseEntity.ok(estatisticasService.calcularEstatisticasTransacoes(intervaloBusca));
    }

}
