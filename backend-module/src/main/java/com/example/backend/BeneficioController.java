package com.example.backend;

import com.example.backend.dto.BeneficioRequest;
import com.example.backend.dto.TransferRequest;
import com.example.backend.entity.Beneficio;
import com.example.backend.service.BeneficioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/v1/beneficios")
@CrossOrigin(origins = "*")
public class BeneficioController {

    @Autowired
    private BeneficioService beneficioService;

    /**
     * GET /api/v1/beneficios - Listar todos os beneficiários
     */
    @GetMapping
    public ResponseEntity<List<Beneficio>> listarTodos() {
        List<Beneficio> beneficios = beneficioService.listarTodos();
        return ResponseEntity.ok(beneficios);
    }

    /**
     * GET /api/v1/beneficios/{id} - Buscar beneficiário por ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<?> buscarPorId(@PathVariable Long id) {
        var beneficio = beneficioService.buscarPorId(id);
        if (beneficio.isPresent()) {
            return ResponseEntity.ok(beneficio.get());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("erro", "Beneficiário não encontrado com ID: " + id));
        }
    }

    /**
     * POST /api/v1/beneficios - Criar novo beneficiário
     */
    @PostMapping
    public ResponseEntity<?> criar(@RequestBody BeneficioRequest request) {
        try {
            Beneficio beneficio = beneficioService.criar(
                request.getNome(),
                request.getDescricao(),
                request.getValor(),
                request.getAtivo()
            );
            return ResponseEntity.status(HttpStatus.CREATED).body(beneficio);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(Map.of("erro", e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(Map.of("erro", "Erro ao criar beneficiário", "detalhes", e.getMessage()));
        }
    }

    /**
     * PUT /api/v1/beneficios/{id} - Atualizar beneficiário
     */
    @PutMapping("/{id}")
    public ResponseEntity<?> atualizar(
        @PathVariable Long id,
        @RequestBody BeneficioRequest request) {
        try {
            Beneficio beneficio = beneficioService.atualizar(
                id,
                request.getNome(),
                request.getDescricao(),
                request.getValor(),
                request.getAtivo()
            );
            return ResponseEntity.ok(beneficio);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("erro", e.getMessage()));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(Map.of("erro", e.getMessage()));
        }
    }

    /**
     * DELETE /api/v1/beneficios/{id} - Deletar beneficiário
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletar(@PathVariable Long id) {
        try {
            beneficioService.deletar(id);
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("erro", e.getMessage()));
        }
    }

    /**
     * POST /api/v1/beneficios/transfer - Transferir valor entre beneficiários
     */
    @PostMapping("/transfer")
    public ResponseEntity<?> transferir(@RequestBody TransferRequest request) {
        try {
            beneficioService.transferir(request.getFromId(), request.getToId(), request.getAmount());
            return ResponseEntity.ok(Map.of("mensagem", "Transferência realizada com sucesso"));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(Map.of("erro", e.getMessage()));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(Map.of("erro", e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(Map.of("erro", "Erro ao processar transferência", "detalhes", e.getMessage()));
        }
    }
}
