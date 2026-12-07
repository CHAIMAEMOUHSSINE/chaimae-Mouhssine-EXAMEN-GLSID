package net.chaimae.transferservice.common.events;

import net.chaimae.transferservice.common.enums.TransferType;
import net.chaimae.transferservice.common.enums.TransferStatus;

import java.math.BigDecimal;
import java.time.Instant;

public record TransferCreatedEvent(
        String id,
        String beneficiaryId,
        String sourceRib,
        BigDecimal amount,
        String description,
        Instant date,
        TransferType type,
        TransferStatus status
) {
}