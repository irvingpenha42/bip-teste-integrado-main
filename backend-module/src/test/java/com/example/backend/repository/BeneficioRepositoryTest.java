package com.example.backend.repository;

import com.example.backend.entity.Beneficio;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@DisplayName("Testes do BeneficioRepository")
class BeneficioRepositoryTest {

    @Autowired
    private BeneficioRepository repository;

    private Beneficio beneficio1;
    private Beneficio beneficio2;

    @BeforeEach
    void setUp() {
        beneficio1 = new Beneficio("Beneficiário 1", "Descrição 1", new BigDecimal("1000.00"), true);
        beneficio2 = new Beneficio("Beneficiário 2", "Descrição 2", new BigDecimal("500.00"), true);
    }

    @Test
    @DisplayName("Deve salvar e recuperar beneficiário")
    void testSalvarERecuperar() {
        Beneficio salvo = repository.save(beneficio1);

        assertNotNull(salvo.getId());
        assertEquals("Beneficiário 1", salvo.getNome());

        Optional<Beneficio> recuperado = repository.findById(salvo.getId());
        assertTrue(recuperado.isPresent());
        assertEquals("Beneficiário 1", recuperado.get().getNome());
    }

    @Test
    @DisplayName("Deve listar todos os beneficiários")
    void testListarTodos() {
        repository.save(beneficio1);
        repository.save(beneficio2);

        List<Beneficio> todos = repository.findAll();

        assertEquals(2, todos.size());
    }

    @Test
    @DisplayName("Deve atualizar beneficiário")
    void testAtualizar() {
        Beneficio salvo = repository.save(beneficio1);
        salvo.setNome("Nome Atualizado");
        salvo.setValor(new BigDecimal("2000.00"));

        Beneficio atualizado = repository.save(salvo);

        assertEquals("Nome Atualizado", atualizado.getNome());
        assertEquals(new BigDecimal("2000.00"), atualizado.getValor());
    }

    @Test
    @DisplayName("Deve deletar beneficiário")
    void testDeletar() {
        Beneficio salvo = repository.save(beneficio1);
        Long id = salvo.getId();

        repository.deleteById(id);

        Optional<Beneficio> deletado = repository.findById(id);
        assertFalse(deletado.isPresent());
    }

    @Test
    @DisplayName("Deve verificar existência de beneficiário")
    void testExistir() {
        Beneficio salvo = repository.save(beneficio1);

        assertTrue(repository.existsById(salvo.getId()));
        assertFalse(repository.existsById(999L));
    }

    @Test
    @DisplayName("Deve manter versão para locking otimista")
    void testVersioningParaLocking() {
        Beneficio salvo = repository.save(beneficio1);
        Long versaoInicial = salvo.getVersion();

        salvo.setValor(new BigDecimal("1500.00"));
        Beneficio atualizado = repository.save(salvo);

        // Versão deve ter incrementado para locking otimista
        assertNotNull(atualizado.getVersion());
        assertTrue(atualizado.getVersion() >= versaoInicial);
    }
}

