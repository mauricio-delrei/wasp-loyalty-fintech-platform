package com.wasp.payment.infrastructure.adapter;

import com.wasp.payment.application.port.out.PaymentRepository;
import com.wasp.payment.domain.model.Payment;
import com.wasp.payment.infrastructure.persistence.PaymentJpaEntity;
import com.wasp.payment.infrastructure.persistence.SpringDataPaymentRepository;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.time.Clock;
import java.util.Optional;
import java.util.UUID;

@Repository
public class PaymentPersistenceAdapter implements PaymentRepository {

    private final SpringDataPaymentRepository repository;
    private final Clock clock;

    public PaymentPersistenceAdapter(
            SpringDataPaymentRepository repository,
            Clock clock
    ) {
        this.repository = repository;
        this.clock = clock;
    }

    @Override
    @Transactional
    public Payment save(Payment payment) {
        PaymentJpaEntity entity = PaymentJpaEntity.fromDomain(payment);

        return repository.save(entity).toDomain(clock);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Payment> findById(UUID id) {
        return repository.findById(id)
                .map(entity -> entity.toDomain(clock));
    }
    
}
