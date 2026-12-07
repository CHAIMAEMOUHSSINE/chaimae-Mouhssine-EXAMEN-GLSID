package net.chaimae.beneficiaryservice.common.events;

import net.chaimae.beneficiaryservice.common.enums.PersonType;

public record BeneficiaryCreatedEvent(
        String id,
        String firstName,
        String lastName,
        String rib,
        PersonType personType
) {
}