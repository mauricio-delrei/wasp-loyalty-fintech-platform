package com.wasp.payment.infrastructure.persistence;

import com.wasp.payment.domain.model.Payment;
import com.wasp.payment.domain.model.PaymentStatus;
import com.wasp.payment.domain.valueobject.Money;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Clock;
import java.time.Instant;
import java.util.Currency;
import java.util.UUID;

@Entity
@Table(name = "payments")
public class PaymentJpaEntity {

    @Id
    @Column(nullable = false, updatable = false)
    private UUID id;

    @Column(nullable = false, precision = 19, scale = 4)
    private BigDecimal amount;

    @Column(nullable = false, length = 3)
    private String currency;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private PaymentStatus status;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    protected PaymentJpaEntity() {
    }

    public static PaymentJpaEntity fromDomain(Payment payment) {
        PaymentJpaEntity entity = new PaymentJpaEntity();

        entity.id = payment.getId();
        entity.amount = payment.getAmount().amount();
        entity.currency = payment.getAmount().currency().getCurrencyCode();
        entity.status = payment.getStatus();
        entity.createdAt = payment.getCreatedAt();
        entity.updatedAt = payment.getUpdatedAt();

        return entity;
    }

    public Payment toDomain(Clock clock) {
        Money money = new Money(
                amount,
                Currency.getInstance(currency)
        );

        return Payment.reconstitute(
                id,
                money,
                status,
                createdAt,
                updatedAt,
                clock
        );
    }
    
}
