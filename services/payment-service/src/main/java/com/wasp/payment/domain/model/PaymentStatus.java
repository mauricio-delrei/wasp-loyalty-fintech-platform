package com.wasp.payment.domain.model;

public enum PaymentStatus {

    PENDING("Pending"),
    PROCESSING("Processing"),
    COMPLETED("Completed"),
    FAILED("Failed"),
    CANCELLED("Cancelled");

    private final String displayName;

    PaymentStatus(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    public boolean canTransitionTo(PaymentStatus target) {

        if (target == null) {
            return false;
        }

        return switch (this) {
            case PENDING ->
                    target == PROCESSING
                    || target == CANCELLED;

            case PROCESSING ->
                    target == COMPLETED
                    || target == FAILED;

            case COMPLETED, FAILED, CANCELLED -> false;
        };
    }
}
