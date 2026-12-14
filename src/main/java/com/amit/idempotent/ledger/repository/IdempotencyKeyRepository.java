package com.amit.idempotent.ledger.repository;

import com.amit.idempotent.ledger.entity.IdempotencyKey;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface IdempotencyKeyRepository
        extends JpaRepository<IdempotencyKey, Long> {

    Optional<IdempotencyKey> findByIdempotencyKey(
            String idempotencyKey
    );
}