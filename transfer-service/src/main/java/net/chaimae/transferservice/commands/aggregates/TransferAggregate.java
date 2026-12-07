package net.chaimae.transferservice.commands.aggregates;

import net.chaimae.transferservice.commands.commands.*;
import net.chaimae.transferservice.common.enums.*;
import net.chaimae.transferservice.common.events.*;

import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.spring.stereotype.Aggregate;

import java.math.BigDecimal;
import java.time.Instant;

import static org.axonframework.modelling.command.AggregateLifecycle.apply;

@Aggregate
public class TransferAggregate {

    @AggregateIdentifier
    private String id;

    private String beneficiaryId;
    private String sourceRib;
    private BigDecimal amount;
    private String description;
    private Instant date;
    private TransferType type;
    private TransferStatus status;

    public TransferAggregate() {
    }

    // =========================
    // CREATE TRANSFER
    // =========================

    @CommandHandler
    public TransferAggregate(CreateTransferCommand command) {

        // Rule 1: Amount > 100 DH
        if (command.amount() == null ||
                command.amount().compareTo(
                        new BigDecimal("100")
                ) <= 0) {

            throw new IllegalArgumentException(
                    "Transfer amount must be greater than 100 DH"
            );
        }

        // Rule 2: Validate source RIB
        if (command.sourceRib() == null ||
                !command.sourceRib().matches("[0-9]{24}")) {

            throw new IllegalArgumentException(
                    "Invalid source RIB"
            );
        }

        // Rule 3: Check account balance
        BigDecimal balance = getAccountBalance(
                command.sourceRib()
        );

        if (balance.compareTo(command.amount()) < 0) {

            throw new IllegalArgumentException(
                    "Insufficient account balance"
            );
        }

        // Rule 4: Beneficiary ID required
        if (command.beneficiaryId() == null ||
                command.beneficiaryId().isBlank()) {

            throw new IllegalArgumentException(
                    "Beneficiary ID is required"
            );
        }

        if (command.type() == null) {
            throw new IllegalArgumentException(
                    "Transfer type is required"
            );
        }

        apply(new TransferCreatedEvent(
                command.id(),
                command.beneficiaryId(),
                command.sourceRib(),
                command.amount(),
                command.description(),
                command.date(),
                command.type(),
                TransferStatus.PENDING
        ));
    }

    // =========================
    // EXECUTE TRANSFER
    // =========================

    @CommandHandler
    public void handle(ExecuteTransferCommand command) {

        validatePendingStatus();

        apply(new TransferExecutedEvent(command.id()));
    }

    // =========================
    // REJECT TRANSFER
    // =========================

    @CommandHandler
    public void handle(RejectTransferCommand command) {

        validatePendingStatus();

        apply(new TransferRejectedEvent(command.id()));
    }

    // =========================
    // CANCEL TRANSFER
    // =========================

    @CommandHandler
    public void handle(CancelTransferCommand command) {

        validatePendingStatus();

        apply(new TransferCanceledEvent(command.id()));
    }

    // =========================
    // EVENT SOURCING HANDLERS
    // =========================

    @EventSourcingHandler
    public void on(TransferCreatedEvent event) {

        this.id = event.id();
        this.beneficiaryId = event.beneficiaryId();
        this.sourceRib = event.sourceRib();
        this.amount = event.amount();
        this.description = event.description();
        this.date = event.date();
        this.type = event.type();
        this.status = event.status();
    }

    @EventSourcingHandler
    public void on(TransferExecutedEvent event) {

        this.status = TransferStatus.EXECUTED;
    }

    @EventSourcingHandler
    public void on(TransferRejectedEvent event) {

        this.status = TransferStatus.REJECTED;
    }

    @EventSourcingHandler
    public void on(TransferCanceledEvent event) {

        this.status = TransferStatus.CANCELED;
    }

    // =========================
    // BUSINESS RULES
    // =========================

    private void validatePendingStatus() {

        if (this.status != TransferStatus.PENDING) {

            throw new IllegalStateException(
                    "Invalid state transition: transfer is already "
                            + this.status
            );
        }
    }

    // Simulation of external banking REST service
    private BigDecimal getAccountBalance(String rib) {

        return new BigDecimal("10000.00");
    }
}