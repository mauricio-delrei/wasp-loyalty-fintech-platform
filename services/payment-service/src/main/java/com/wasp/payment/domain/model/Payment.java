package com.wasp.payment.domain.model;

import com.wasp.payment.domain.exception.InvalidPaymentStateTransitionException;
import com.wasp.payment.domain.valueobject.Money;

import java.time.Clock;
import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

public class Payment {

    private final UUID id;
    private final Money amount;
    private final Instant createdAt;
    private final Clock clock;

    private PaymentStatus status;
    private Instant updatedAt;

    private Payment(
            UUID id,
            Money amount,
            PaymentStatus status,
            Instant createdAt,
            Instant updatedAt,
            Clock clock
    ) {
        this.id = Objects.requireNonNull(
                id, "Payment ID cannot be null"
        );

        this.amount = Objects.requireNonNull(
                amount, "Amount cannot be null"
        );

        this.status = Objects.requireNonNull(
                status, "Status cannot be null"
        );

        this.createdAt = Objects.requireNonNull(
                createdAt, "CreatedAt cannot be null"
        );

        this.updatedAt = Objects.requireNonNull(
                updatedAt, "UpdatedAt cannot be null"
        );

        this.clock = Objects.requireNonNull(
                clock, "Clock cannot be null"
        );

        if (updatedAt.isBefore(createdAt)) {
            throw new IllegalArgumentException(
                    "UpdatedAt cannot be before CreatedAt"
            );
        }
    }

    public static Payment create(Money amount, Clock clock) {
        Objects.requireNonNull(amount, "Amount cannot be null");
        Objects.requireNonNull(clock, "Clock cannot be null");

        Instant now = clock.instant();

        return new Payment(
                UUID.randomUUID(),
                amount,
                PaymentStatus.PENDING,
                now,
                now,
                clock
        );
    }

    public static Payment reconstitute(
            UUID id,
            Money amount,
            PaymentStatus status,
            Instant createdAt,
            Instant updatedAt,
            Clock clock
    ) {
        return new Payment(
                id,
                amount,
                status,
                createdAt,
                updatedAt,
                clock
        );
    }

    public void startProcessing() {
        transitionTo(PaymentStatus.PROCESSING);
    }

    public void complete() {
        transitionTo(PaymentStatus.COMPLETED);
    }

    public void fail() {
        transitionTo(PaymentStatus.FAILED);
    }

    public void cancel() {
        transitionTo(PaymentStatus.CANCELLED);
    }

    private void transitionTo(PaymentStatus newStatus) {
        Objects.requireNonNull(
                newStatus, "New status cannot be null"
        );

        if (!status.canTransitionTo(newStatus)) {
            throw new InvalidPaymentStateTransitionException(
                    "Cannot transition payment from "
                            + status + " to " + newStatus
            );
        }

        this.status = newStatus;
        this.updatedAt = clock.instant();
    }

    public UUID getId() {
        return id;
    }

    public Money getAmount() {
        return amount;
    }

    public PaymentStatus getStatus() {
        return status;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }
    
}
