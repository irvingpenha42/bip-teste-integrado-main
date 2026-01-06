package com.example.backend.service;

import com.example.backend.entity.Beneficio;
import com.example.backend.repository.BeneficioRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@DisplayName("Testes do BeneficioService")
class BeneficioServiceTest {

    @Mock
    private BeneficioRepository repository;

    @InjectMocks
    private BeneficioService service;

    private Beneficio beneficio1;
    private Beneficio beneficio2;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        beneficio1 = new Beneficio("Beneficiário 1", "Descrição 1", new BigDecimal("1000.00"), true);
        beneficio1.setId(1L);
        beneficio1.setVersion(0L);

        beneficio2 = new Beneficio("Beneficiário 2", "Descrição 2", new BigDecimal("500.00"), true);
        beneficio2.setId(2L);
        beneficio2.setVersion(0L);
    }

    @Test
    @DisplayName("Deve criar um novo beneficiário com sucesso")
    void testCriarBeneficio() {
        Beneficio novo = new Beneficio("Novo", "Desc", new BigDecimal("100.00"), true);
        when(repository.save(any(Beneficio.class))).thenReturn(novo);

        Beneficio resultado = service.criar("Novo", "Desc", new BigDecimal("100.00"), true);

        assertNotNull(resultado);
        assertEquals("Novo", resultado.getNome());
        verify(repository, times(1)).save(any(Beneficio.class));
    }

    @Test
    @DisplayName("Deve lançar exceção ao criar com nome vazio")
    void testCriarComNomeVazio() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.criar("", "Desc", new BigDecimal("100.00"), true);
        });
    }

    @Test
    @DisplayName("Deve lançar exceção ao criar com valor negativo")
    void testCriarComValorNegativo() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.criar("Nome", "Desc", new BigDecimal("-100.00"), true);
        });
    }

    @Test
    @DisplayName("Deve buscar beneficiário por ID")
    void testBuscarPorId() {
        when(repository.findById(1L)).thenReturn(Optional.of(beneficio1));

        Optional<Beneficio> resultado = service.buscarPorId(1L);

        assertTrue(resultado.isPresent());
        assertEquals(1L, resultado.get().getId());
    }

    @Test
    @DisplayName("Deve retornar vazio ao buscar ID inexistente")
    void testBuscarPorIdInexistente() {
        when(repository.findById(999L)).thenReturn(Optional.empty());

        Optional<Beneficio> resultado = service.buscarPorId(999L);

        assertFalse(resultado.isPresent());
    }

    @Test
    @DisplayName("Deve atualizar beneficiário com sucesso")
    void testAtualizarBeneficio() {
        when(repository.findById(1L)).thenReturn(Optional.of(beneficio1));
        when(repository.save(any(Beneficio.class))).thenReturn(beneficio1);

        Beneficio resultado = service.atualizar(1L, "Novo Nome", "Nova Desc", new BigDecimal("2000.00"), false);

        assertEquals("Novo Nome", resultado.getNome());
        verify(repository, times(1)).save(any(Beneficio.class));
    }

    @Test
    @DisplayName("Deve lançar exceção ao atualizar ID inexistente")
    void testAtualizarIdInexistente() {
        when(repository.findById(999L)).thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class, () -> {
            service.atualizar(999L, "Nome", "Desc", new BigDecimal("100.00"), true);
        });
    }

    @Test
    @DisplayName("Deve deletar beneficiário com sucesso")
    void testDeletarBeneficio() {
        when(repository.existsById(1L)).thenReturn(true);
        doNothing().when(repository).deleteById(1L);

        service.deletar(1L);

        verify(repository, times(1)).deleteById(1L);
    }

    @Test
    @DisplayName("Deve lançar exceção ao deletar ID inexistente")
    void testDeletarIdInexistente() {
        when(repository.existsById(999L)).thenReturn(false);

        assertThrows(IllegalArgumentException.class, () -> {
            service.deletar(999L);
        });
    }

    @Test
    @DisplayName("Deve transferir valor com sucesso")
    void testTransferirComSucesso() {
        when(repository.findById(1L)).thenReturn(Optional.of(beneficio1));
        when(repository.findById(2L)).thenReturn(Optional.of(beneficio2));

        service.transferir(1L, 2L, new BigDecimal("100.00"));

        assertEquals(new BigDecimal("900.00"), beneficio1.getValor());
        assertEquals(new BigDecimal("600.00"), beneficio2.getValor());
        verify(repository, times(2)).save(any(Beneficio.class));
    }

    @Test
    @DisplayName("Deve lançar exceção ao transferir valor maior que saldo")
    void testTransferirSaldoInsuficiente() {
        when(repository.findById(1L)).thenReturn(Optional.of(beneficio1));
        when(repository.findById(2L)).thenReturn(Optional.of(beneficio2));

        assertThrows(IllegalArgumentException.class, () -> {
            service.transferir(1L, 2L, new BigDecimal("2000.00"));
        });
    }

    @Test
    @DisplayName("Deve lançar exceção ao transferir para mesma conta")
    void testTransferirMesmaConta() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.transferir(1L, 1L, new BigDecimal("100.00"));
        });
    }

    @Test
    @DisplayName("Deve lançar exceção ao transferir com beneficiário inativo")
    void testTransferirBeneficiarioInativo() {
        beneficio1.setAtivo(false);
        when(repository.findById(1L)).thenReturn(Optional.of(beneficio1));
        when(repository.findById(2L)).thenReturn(Optional.of(beneficio2));

        assertThrows(IllegalArgumentException.class, () -> {
            service.transferir(1L, 2L, new BigDecimal("100.00"));
        });
    }

    @Test
    @DisplayName("Deve lançar exceção ao transferir com valor zero")
    void testTransferirValorZero() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.transferir(1L, 2L, BigDecimal.ZERO);
        });
    }
}

