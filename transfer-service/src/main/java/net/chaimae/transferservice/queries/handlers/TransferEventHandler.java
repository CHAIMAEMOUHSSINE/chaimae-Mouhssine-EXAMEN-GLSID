package net.chaimae.transferservice.queries.handlers;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import net.chaimae.transferservice.common.enums.TransferStatus;
import net.chaimae.transferservice.common.events.*;
import net.chaimae.transferservice.queries.entities.Transfer;
import net.chaimae.transferservice.queries.repositories.TransferRepository;
import net.chaimae.transferservice.queries.queries.*;

import org.axonframework.eventhandling.EventHandler;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class TransferEventHandler {

    private final TransferRepository transferRepository;

    // =========================
    // EVENT HANDLERS
    // =========================

    @EventHandler
    public void on(TransferCreatedEvent event) {

        Transfer transfer = Transfer.builder()
                .id(event.id())
                .beneficiaryId(event.beneficiaryId())
                .sourceRib(event.sourceRib())
                .amount(event.amount())
                .description(event.description())
                .date(event.date())
                .type(event.type())
                .status(event.status())
                .build();

        transferRepository.save(transfer);

        log.info("Transfer created: {}", event.id());
    }

    @EventHandler
    public void on(TransferExecutedEvent event) {

        updateStatus(
                event.id(),
                TransferStatus.EXECUTED
        );
    }

    @EventHandler
    public void on(TransferRejectedEvent event) {

        updateStatus(
                event.id(),
                TransferStatus.REJECTED
        );
    }

    @EventHandler
    public void on(TransferCanceledEvent event) {

        updateStatus(
                event.id(),
                TransferStatus.CANCELED
        );
    }

    private void updateStatus(
            String id,
            TransferStatus status) {

        Transfer transfer = transferRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalStateException(
                                "Transfer projection not found"
                        )
                );

        transfer.setStatus(status);

        transferRepository.save(transfer);

        log.info("Transfer {} updated to {}", id, status);
    }

    // =========================
    // QUERY HANDLERS
    // =========================

    @QueryHandler
    public List<Transfer> handle(GetAllTransfersQuery query) {

        return transferRepository.findAll();
    }

    @QueryHandler
    public Transfer handle(GetTransferByIdQuery query) {

        return transferRepository.findById(query.id())
                .orElse(null);
    }

    @QueryHandler
    public List<Transfer> handle(
            GetTransfersByStatusQuery query) {

        return transferRepository.findByStatus(
                query.status()
        );
    }
}