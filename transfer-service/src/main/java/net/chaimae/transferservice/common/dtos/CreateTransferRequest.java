package net.chaimae.transferservice.common.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import net.chaimae.transferservice.common.enums.TransferType;

import java.math.BigDecimal;

public record CreateTransferRequest(

        @NotBlank
        String beneficiaryId,

        @NotBlank
        String sourceRib,

        @NotNull
        BigDecimal amount,

        String description,

        @NotNull
        TransferType type

) {
}