package net.chaimae.transferservice.queries.controllers;

import lombok.RequiredArgsConstructor;

import net.chaimae.transferservice.common.enums.TransferStatus;
import net.chaimae.transferservice.queries.entities.Transfer;
import net.chaimae.transferservice.queries.queries.*;

import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/transfers")
@RequiredArgsConstructor
public class TransferQueryController {

    private final QueryGateway queryGateway;

    @GetMapping
    public CompletableFuture<List<Transfer>> getAllTransfers() {

        return queryGateway.query(
                new GetAllTransfersQuery(),
                ResponseTypes.multipleInstancesOf(Transfer.class)
        );
    }

    @GetMapping("/{id}")
    public CompletableFuture<ResponseEntity<Transfer>> getById(
            @PathVariable String id) {

        return queryGateway.query(
                new GetTransferByIdQuery(id),
                ResponseTypes.instanceOf(Transfer.class)
        ).thenApply(transfer ->
                transfer == null
                        ? ResponseEntity.notFound().build()
                        : ResponseEntity.ok(transfer)
        );
    }

    @GetMapping("/status/{status}")
    public CompletableFuture<List<Transfer>> getByStatus(
            @PathVariable TransferStatus status) {

        return queryGateway.query(
                new GetTransfersByStatusQuery(status),
                ResponseTypes.multipleInstancesOf(Transfer.class)
        );
    }
}