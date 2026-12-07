package net.chaimae.beneficiaryservice.queries.controllers;

import lombok.RequiredArgsConstructor;

import net.chaimae.beneficiaryservice.queries.entities.Beneficiary;
import net.chaimae.beneficiaryservice.queries.queries.GetAllBeneficiariesQuery;
import net.chaimae.beneficiaryservice.queries.queries.GetBeneficiaryByIdQuery;

import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/beneficiaries")
@RequiredArgsConstructor
public class BeneficiaryQueryController {

    private final QueryGateway queryGateway;

    @GetMapping
    public CompletableFuture<List<Beneficiary>> getAllBeneficiaries() {

        return queryGateway.query(
                new GetAllBeneficiariesQuery(),
                ResponseTypes.multipleInstancesOf(Beneficiary.class)
        );
    }

    @GetMapping("/{id}")
    public CompletableFuture<ResponseEntity<Beneficiary>> getBeneficiaryById(
            @PathVariable String id) {

        return queryGateway.query(
                new GetBeneficiaryByIdQuery(id),
                ResponseTypes.instanceOf(Beneficiary.class)
        ).thenApply(beneficiary ->
                beneficiary == null
                        ? ResponseEntity.notFound().build()
                        : ResponseEntity.ok(beneficiary)
        );
    }
}