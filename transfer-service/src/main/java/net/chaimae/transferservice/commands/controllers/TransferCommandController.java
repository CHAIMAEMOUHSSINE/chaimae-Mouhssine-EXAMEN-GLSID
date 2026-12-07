package net.chaimae.transferservice.commands.controllers;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import net.chaimae.transferservice.commands.commands.*;
import net.chaimae.transferservice.common.dtos.CreateTransferRequest;

import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/transfers")
@RequiredArgsConstructor
public class TransferCommandController {

    private final CommandGateway commandGateway;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CompletableFuture<Map<String, String>> createTransfer(
            @Valid @RequestBody CreateTransferRequest request) {

        String id = UUID.randomUUID().toString();

        CreateTransferCommand command =
                new CreateTransferCommand(
                        id,
                        request.beneficiaryId(),
                        request.sourceRib(),
                        request.amount(),
                        request.description(),
                        Instant.now(),
                        request.type()
                );

        return commandGateway.<String>send(command)
                .thenApply(result -> Map.of(
                        "id", id,
                        "status", "PENDING",
                        "message", "Transfer created successfully"
                ));
    }

    @PutMapping("/{id}/execute")
    public CompletableFuture<Map<String, String>> execute(
            @PathVariable String id) {

        return commandGateway.send(
                new ExecuteTransferCommand(id)
        ).thenApply(result -> Map.of(
                "id", id,
                "status", "EXECUTED"
        ));
    }

    @PutMapping("/{id}/reject")
    public CompletableFuture<Map<String, String>> reject(
            @PathVariable String id) {

        return commandGateway.send(
                new RejectTransferCommand(id)
        ).thenApply(result -> Map.of(
                "id", id,
                "status", "REJECTED"
        ));
    }

    @PutMapping("/{id}/cancel")
    public CompletableFuture<Map<String, String>> cancel(
            @PathVariable String id) {

        return commandGateway.send(
                new CancelTransferCommand(id)
        ).thenApply(result -> Map.of(
                "id", id,
                "status", "CANCELED"
        ));
    }
}