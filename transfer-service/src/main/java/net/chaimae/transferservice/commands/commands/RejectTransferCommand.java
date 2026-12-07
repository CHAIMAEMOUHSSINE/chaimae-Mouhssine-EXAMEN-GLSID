package net.chaimae.transferservice.commands.commands;

import org.axonframework.modelling.command.TargetAggregateIdentifier;

public record RejectTransferCommand(

        @TargetAggregateIdentifier
        String id

) {
}