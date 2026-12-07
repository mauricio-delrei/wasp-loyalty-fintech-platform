package com.wasp.payment.infrastructure.persistence;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface SpringDataPaymentRepository
        extends JpaRepository<PaymentJpaEntity, UUID> {
    
}
