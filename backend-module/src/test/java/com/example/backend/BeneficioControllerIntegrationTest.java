package com.example.backend;

import com.example.backend.dto.BeneficioRequest;
import com.example.backend.dto.TransferRequest;
import com.example.backend.entity.Beneficio;
import com.example.backend.repository.BeneficioRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import java.math.BigDecimal;

import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@DisplayName("Testes de Integração - BeneficioController")
class BeneficioControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private BeneficioRepository repository;

    @Autowired
    private ObjectMapper objectMapper;

    private Beneficio beneficio1;
    private Beneficio beneficio2;

    @BeforeEach
    void setUp() {
        repository.deleteAll();

        beneficio1 = new Beneficio("Beneficiário A", "Descrição A", new BigDecimal("1000.00"), true);
        beneficio2 = new Beneficio("Beneficiário B", "Descrição B", new BigDecimal("500.00"), true);

        repository.save(beneficio1);
        repository.save(beneficio2);
    }

    @Test
    @DisplayName("GET /api/v1/beneficios - Listar todos com sucesso")
    void testListarTodos() throws Exception {
        mockMvc.perform(get("/api/v1/beneficios")
                .contentType(MediaType.APPLICATION_JSON))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$", hasSize(2)));
    }

    @Test
    @DisplayName("GET /api/v1/beneficios/{id} - Buscar por ID com sucesso")
    void testBuscarPorId() throws Exception {
        mockMvc.perform(get("/api/v1/beneficios/" + beneficio1.getId())
                .contentType(MediaType.APPLICATION_JSON))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.nome").value("Beneficiário A"));
    }

    @Test
    @DisplayName("GET /api/v1/beneficios/{id} - Retornar 404 para ID inexistente")
    void testBuscarPorIdInexistente() throws Exception {
        mockMvc.perform(get("/api/v1/beneficios/999")
                .contentType(MediaType.APPLICATION_JSON))
            .andExpect(status().isNotFound())
            .andExpect(jsonPath("$.erro").exists());
    }

    @Test
    @DisplayName("POST /api/v1/beneficios - Criar novo com sucesso")
    void testCriarBeneficio() throws Exception {
        BeneficioRequest request = new BeneficioRequest(
            "Novo Beneficiário",
            "Descrição Nova",
            new BigDecimal("750.00"),
            true
        );

        mockMvc.perform(post("/api/v1/beneficios")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.nome").value("Novo Beneficiário"));
    }

    @Test
    @DisplayName("POST /api/v1/beneficios - Retornar erro com dados inválidos")
    void testCriarBeneficiarioInvalido() throws Exception {
        BeneficioRequest request = new BeneficioRequest(
            "",
            "Descrição",
            new BigDecimal("100.00"),
            true
        );

        mockMvc.perform(post("/api/v1/beneficios")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.erro").exists());
    }

    @Test
    @DisplayName("PUT /api/v1/beneficios/{id} - Atualizar com sucesso")
    void testAtualizarBeneficio() throws Exception {
        BeneficioRequest request = new BeneficioRequest(
            "Nome Atualizado",
            "Descrição Atualizada",
            new BigDecimal("1500.00"),
            false
        );

        mockMvc.perform(put("/api/v1/beneficios/" + beneficio1.getId())
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.nome").value("Nome Atualizado"));
    }

    @Test
    @DisplayName("PUT /api/v1/beneficios/{id} - Retornar 404 para ID inexistente")
    void testAtualizarBeneficiarioInexistente() throws Exception {
        BeneficioRequest request = new BeneficioRequest(
            "Nome",
            "Desc",
            new BigDecimal("100.00"),
            true
        );

        mockMvc.perform(put("/api/v1/beneficios/999")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
            .andExpect(status().isNotFound())
            .andExpect(jsonPath("$.erro").exists());
    }

    @Test
    @DisplayName("DELETE /api/v1/beneficios/{id} - Deletar com sucesso")
    void testDeletarBeneficio() throws Exception {
        mockMvc.perform(delete("/api/v1/beneficios/" + beneficio1.getId())
                .contentType(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());
    }

    @Test
    @DisplayName("DELETE /api/v1/beneficios/{id} - Retornar 404 para ID inexistente")
    void testDeletarBeneficiarioInexistente() throws Exception {
        mockMvc.perform(delete("/api/v1/beneficios/999")
                .contentType(MediaType.APPLICATION_JSON))
            .andExpect(status().isNotFound())
            .andExpect(jsonPath("$.erro").exists());
    }

    @Test
    @DisplayName("POST /api/v1/beneficios/transfer - Transferir com sucesso")
    void testTransferirComSucesso() throws Exception {
        TransferRequest request = new TransferRequest(
            beneficio1.getId(),
            beneficio2.getId(),
            new BigDecimal("100.00")
        );

        mockMvc.perform(post("/api/v1/beneficios/transfer")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.mensagem").value("Transferência realizada com sucesso"));

        // Verificar saldos atualizados
        Beneficio b1 = repository.findById(beneficio1.getId()).get();
        Beneficio b2 = repository.findById(beneficio2.getId()).get();

        assert b1.getValor().compareTo(new BigDecimal("900.00")) == 0;
        assert b2.getValor().compareTo(new BigDecimal("600.00")) == 0;
    }

    @Test
    @DisplayName("POST /api/v1/beneficios/transfer - Erro com saldo insuficiente")
    void testTransferirSaldoInsuficiente() throws Exception {
        TransferRequest request = new TransferRequest(
            beneficio1.getId(),
            beneficio2.getId(),
            new BigDecimal("2000.00")
        );

        mockMvc.perform(post("/api/v1/beneficios/transfer")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.erro").exists());
    }

    @Test
    @DisplayName("POST /api/v1/beneficios/transfer - Erro ao transferir para mesma conta")
    void testTransferirMesmaConta() throws Exception {
        TransferRequest request = new TransferRequest(
            beneficio1.getId(),
            beneficio1.getId(),
            new BigDecimal("100.00")
        );

        mockMvc.perform(post("/api/v1/beneficios/transfer")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.erro").exists());
    }

    @Test
    @DisplayName("POST /api/v1/beneficios/transfer - Erro com beneficiário inativo")
    void testTransferirBeneficiarioInativo() throws Exception {
        beneficio1.setAtivo(false);
        repository.save(beneficio1);

        TransferRequest request = new TransferRequest(
            beneficio1.getId(),
            beneficio2.getId(),
            new BigDecimal("100.00")
        );

        mockMvc.perform(post("/api/v1/beneficios/transfer")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.erro").exists());
    }
}

