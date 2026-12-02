package com.wasp.payment.domain.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PaymentStatusTest {

    @Test
    void shouldExposeAllPaymentStatuses() {
        assertEquals(5, PaymentStatus.values().length);
    }

    @Test
    void shouldReturnCorrectDisplayNames() {
        assertEquals("Pending", PaymentStatus.PENDING.getDisplayName());
        assertEquals("Processing", PaymentStatus.PROCESSING.getDisplayName());
        assertEquals("Completed", PaymentStatus.COMPLETED.getDisplayName());
        assertEquals("Failed", PaymentStatus.FAILED.getDisplayName());
        assertEquals("Cancelled", PaymentStatus.CANCELLED.getDisplayName());
    }

    @Test
    void shouldResolveStatusByEnumName() {
        assertEquals(
                PaymentStatus.COMPLETED,
                PaymentStatus.valueOf("COMPLETED")
        );
    }
}
