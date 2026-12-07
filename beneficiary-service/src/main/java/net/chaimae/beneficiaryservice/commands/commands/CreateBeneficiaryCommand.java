package net.chaimae.beneficiaryservice.commands.commands;

import net.chaimae.beneficiaryservice.common.enums.PersonType;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

public record CreateBeneficiaryCommand(

        @TargetAggregateIdentifier
        String id,

        String firstName,
        String lastName,
        String rib,
        PersonType personType

) {
}