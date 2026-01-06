package com.example.backend.service;

import com.example.backend.entity.Beneficio;
import com.example.backend.repository.BeneficioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import jakarta.persistence.OptimisticLockException;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class BeneficioService {

    @Autowired
    private BeneficioRepository beneficioRepository;

    /**
     * Listar todos os beneficiários
     */
    public List<Beneficio> listarTodos() {
        return beneficioRepository.findAll();
    }

    /**
     * Buscar beneficiário por ID
     */
    public Optional<Beneficio> buscarPorId(Long id) {
        return beneficioRepository.findById(id);
    }

    /**
     * Criar novo beneficiário
     */
    @Transactional
    public Beneficio criar(String nome, String descricao, BigDecimal valor, Boolean ativo) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome não pode ser vazio");
        }

        if (valor == null || valor.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Valor não pode ser negativo");
        }

        Beneficio beneficio = new Beneficio(nome, descricao, valor, ativo != null ? ativo : true);
        return beneficioRepository.save(beneficio);
    }

    /**
     * Atualizar beneficiário existente
     */
    @Transactional
    public Beneficio atualizar(Long id, String nome, String descricao, BigDecimal valor, Boolean ativo) {
        Beneficio beneficio = beneficioRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Beneficiário não encontrado com ID: " + id));

        if (nome != null && !nome.trim().isEmpty()) {
            beneficio.setNome(nome);
        }

        if (descricao != null) {
            beneficio.setDescricao(descricao);
        }

        if (valor != null && valor.compareTo(BigDecimal.ZERO) >= 0) {
            beneficio.setValor(valor);
        }

        if (ativo != null) {
            beneficio.setAtivo(ativo);
        }

        try {
            return beneficioRepository.save(beneficio);
        } catch (OptimisticLockException e) {
            throw new RuntimeException("Conflito ao atualizar beneficiário: dados foram modificados. Tente novamente.", e);
        }
    }

    /**
     * Deletar beneficiário
     */
    @Transactional
    public void deletar(Long id) {
        if (!beneficioRepository.existsById(id)) {
            throw new IllegalArgumentException("Beneficiário não encontrado com ID: " + id);
        }
        beneficioRepository.deleteById(id);
    }

    /**
     * Transferência entre beneficiários com validações e locking otimista
     */
    @Transactional
    public void transferir(Long fromId, Long toId, BigDecimal amount) {
        // Validação de parâmetros
        if (fromId == null || toId == null) {
            throw new IllegalArgumentException("IDs de origem e destino não podem ser nulos");
        }

        if (fromId.equals(toId)) {
            throw new IllegalArgumentException("Não é possível transferir para a mesma conta");
        }

        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Valor deve ser maior que zero");
        }

        Beneficio from = beneficioRepository.findById(fromId)
            .orElseThrow(() -> new IllegalArgumentException("Beneficiário de origem não encontrado com ID: " + fromId));

        Beneficio to = beneficioRepository.findById(toId)
            .orElseThrow(() -> new IllegalArgumentException("Beneficiário de destino não encontrado com ID: " + toId));

        // Validação de saldo
        if (from.getValor().compareTo(amount) < 0) {
            throw new IllegalArgumentException(
                "Saldo insuficiente. Saldo atual: " + from.getValor() + ", Solicitado: " + amount
            );
        }

        // Validação de status ativo
        if (!from.getAtivo()) {
            throw new IllegalArgumentException("Beneficiário de origem está inativo");
        }

        if (!to.getAtivo()) {
            throw new IllegalArgumentException("Beneficiário de destino está inativo");
        }

        // Realizar transferência
        from.setValor(from.getValor().subtract(amount));
        to.setValor(to.getValor().add(amount));

        try {
            beneficioRepository.save(from);
            beneficioRepository.save(to);
            beneficioRepository.flush();
        } catch (OptimisticLockException e) {
            throw new RuntimeException(
                "Erro de conflito na transferência: dados foram modificados concorrentemente. Tente novamente.",
                e
            );
        }
    }
}

