package net.chaimae.transferservice.queries.queries;

import net.chaimae.transferservice.common.enums.TransferStatus;

public record GetTransfersByStatusQuery(
        TransferStatus status
) {
}