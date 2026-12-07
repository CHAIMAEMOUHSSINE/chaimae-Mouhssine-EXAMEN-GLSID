package net.chaimae.beneficiaryservice.commands.controllers;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import net.chaimae.beneficiaryservice.commands.commands.CreateBeneficiaryCommand;
import net.chaimae.beneficiaryservice.common.dtos.CreateBeneficiaryRequest;

import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/beneficiaries")
@RequiredArgsConstructor
public class BeneficiaryCommandController {

    private final CommandGateway commandGateway;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CompletableFuture<Map<String, String>> createBeneficiary(
            @Valid @RequestBody CreateBeneficiaryRequest request) {

        String id = UUID.randomUUID().toString();

        CreateBeneficiaryCommand command =
                new CreateBeneficiaryCommand(
                        id,
                        request.firstName(),
                        request.lastName(),
                        request.rib(),
                        request.personType()
                );

        return commandGateway.<String>send(command)
                .thenApply(result -> Map.of(
                        "id", id,
                        "message", "Beneficiary created successfully"
                ));
    }
}