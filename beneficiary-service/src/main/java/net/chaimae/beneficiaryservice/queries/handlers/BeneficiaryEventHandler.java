package net.chaimae.beneficiaryservice.queries.handlers;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import net.chaimae.beneficiaryservice.common.events.BeneficiaryCreatedEvent;
import net.chaimae.beneficiaryservice.queries.entities.Beneficiary;
import net.chaimae.beneficiaryservice.queries.repositories.BeneficiaryRepository;
import net.chaimae.beneficiaryservice.queries.queries.GetAllBeneficiariesQuery;
import net.chaimae.beneficiaryservice.queries.queries.GetBeneficiaryByIdQuery;

import org.axonframework.eventhandling.EventHandler;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class BeneficiaryEventHandler {

    private final BeneficiaryRepository beneficiaryRepository;

    // Update the read model when an event is received
    @EventHandler
    public void on(BeneficiaryCreatedEvent event) {

        log.info("BeneficiaryCreatedEvent received: {}", event.id());

        Beneficiary beneficiary = Beneficiary.builder()
                .id(event.id())
                .firstName(event.firstName())
                .lastName(event.lastName())
                .rib(event.rib())
                .personType(event.personType())
                .build();

        beneficiaryRepository.save(beneficiary);

        log.info("Beneficiary projection saved: {}", event.id());
    }

    // Retrieve all beneficiaries
    @QueryHandler
    public List<Beneficiary> handle(GetAllBeneficiariesQuery query) {

        return beneficiaryRepository.findAll();
    }

    // Retrieve a beneficiary by ID
    @QueryHandler
    public Beneficiary handle(GetBeneficiaryByIdQuery query) {

        return beneficiaryRepository.findById(query.id())
                .orElse(null);
    }
}