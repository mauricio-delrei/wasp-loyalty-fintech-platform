package com.wasp.payment.domain.model;

import com.wasp.payment.domain.exception.InvalidPaymentStateTransitionException;
import com.wasp.payment.domain.valueobject.Money;
import org.junit.jupiter.api.Test;

import java.time.Clock;
import java.time.Instant;
import java.time.ZoneOffset;

import static org.junit.jupiter.api.Assertions.*;

class PaymentTest {

    private final Clock clock = Clock.fixed(
            Instant.parse("2026-12-07T14:00:00Z"),
            ZoneOffset.UTC
    );

    private Payment createPayment() {
        return Payment.create(
                Money.of("100.00", "GBP"),
                clock
        );
    }

    @Test
    void shouldCreatePaymentWithPendingStatus() {
        Payment payment = createPayment();

        assertNotNull(payment.getId());
        assertEquals(Money.of("100.00", "GBP"), payment.getAmount());
        assertEquals(PaymentStatus.PENDING, payment.getStatus());
        assertEquals(clock.instant(), payment.getCreatedAt());
        assertEquals(clock.instant(), payment.getUpdatedAt());
    }

    @Test
    void shouldTransitionFromPendingToProcessing() {
        Payment payment = createPayment();

        payment.startProcessing();

        assertEquals(PaymentStatus.PROCESSING, payment.getStatus());
    }

    @Test
    void shouldTransitionFromProcessingToCompleted() {
        Payment payment = createPayment();

        payment.startProcessing();
        payment.complete();

        assertEquals(PaymentStatus.COMPLETED, payment.getStatus());
    }

    @Test
    void shouldTransitionFromProcessingToFailed() {
        Payment payment = createPayment();

        payment.startProcessing();
        payment.fail();

        assertEquals(PaymentStatus.FAILED, payment.getStatus());
    }

    @Test
    void shouldAllowCancellationFromPending() {
        Payment payment = createPayment();

        payment.cancel();

        assertEquals(PaymentStatus.CANCELLED, payment.getStatus());
    }

    @Test
    void shouldRejectCompletionDirectlyFromPending() {
        Payment payment = createPayment();

        assertThrows(
                InvalidPaymentStateTransitionException.class,
                payment::complete
        );
    }

    @Test
    void shouldRejectProcessingAfterCompletion() {
        Payment payment = createPayment();

        payment.startProcessing();
        payment.complete();

        assertThrows(
                InvalidPaymentStateTransitionException.class,
                payment::startProcessing
        );
    }

    @Test
    void shouldRejectCancellationAfterProcessingStarts() {
        Payment payment = createPayment();

        payment.startProcessing();

        assertThrows(
                InvalidPaymentStateTransitionException.class,
                payment::cancel
        );
    }

    @Test
    void shouldRejectAnyTransitionAfterFailure() {
        Payment payment = createPayment();

        payment.startProcessing();
        payment.fail();

        assertThrows(
                InvalidPaymentStateTransitionException.class,
                payment::complete
        );
    }
    
}
