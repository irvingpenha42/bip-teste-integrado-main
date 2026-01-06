package com.example.ejb;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.OptimisticLockException;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import java.math.BigDecimal;

@Stateless
public class BeneficioEjbService {

    @PersistenceContext
    private EntityManager em;

    /**
     * Transferência entre beneficiários com validações e locking otimista.
     *
     * @param fromId ID do beneficiário que vai enviar
     * @param toId ID do beneficiário que vai receber
     * @param amount Valor da transferência
     * @throws IllegalArgumentException se a transferência for inválida
     * @throws OptimisticLockException se houver conflito de versão (concurrent modification)
     */
    @Transactional
    public void transfer(Long fromId, Long toId, BigDecimal amount) {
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

        // Buscar beneficiários com locking (pessimistic ou via @Version)
        Beneficio from = em.find(Beneficio.class, fromId);
        Beneficio to = em.find(Beneficio.class, toId);

        // Validações de existência
        if (from == null) {
            throw new IllegalArgumentException("Beneficiário de origem (ID: " + fromId + ") não encontrado");
        }

        if (to == null) {
            throw new IllegalArgumentException("Beneficiário de destino (ID: " + toId + ") não encontrado");
        }

        // Validação de saldo
        if (from.getValor().compareTo(amount) < 0) {
            throw new IllegalArgumentException(
                "Saldo insuficiente. Saldo atual: " + from.getValor() + ", Solicitado: " + amount
            );
        }

        // Validação de status ativo
        if (!from.getAtivo() || !to.getAtivo()) {
            throw new IllegalArgumentException("Beneficiários inativos não podem participar de transferências");
        }

        // Realizar transferência
        from.setValor(from.getValor().subtract(amount));
        to.setValor(to.getValor().add(amount));

        // Merge com tratamento de conflito otimista
        try {
            em.merge(from);
            em.merge(to);
            em.flush(); // Força a execução para garantir atomicidade
        } catch (OptimisticLockException e) {
            throw new RuntimeException(
                "Erro de conflito na transferência: os dados foram modificados concorrentemente. Tente novamente.",
                e
            );
        }
    }

    /**
     * Atualizar valor de um benefício
     */
    @Transactional
    public Beneficio updateBeneficio(Long id, BigDecimal novoValor) {
        Beneficio beneficio = em.find(Beneficio.class, id);
        if (beneficio == null) {
            throw new IllegalArgumentException("Beneficiário não encontrado");
        }

        if (novoValor == null || novoValor.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Valor não pode ser negativo");
        }

        beneficio.setValor(novoValor);
        return em.merge(beneficio);
    }
}
