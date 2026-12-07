package net.chaimae.beneficiaryservice.common.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import net.chaimae.beneficiaryservice.common.enums.PersonType;

public record CreateBeneficiaryRequest(

        @NotBlank(message = "First name is required")
        String firstName,

        @NotBlank(message = "Last name is required")
        String lastName,

        @NotBlank(message = "RIB is required")
        String rib,

        @NotNull(message = "Person type is required")
        PersonType personType

) {
}