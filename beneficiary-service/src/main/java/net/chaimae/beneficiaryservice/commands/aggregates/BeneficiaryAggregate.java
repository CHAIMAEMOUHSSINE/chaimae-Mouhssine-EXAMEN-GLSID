package net.chaimae.beneficiaryservice.commands.aggregates;

import net.chaimae.beneficiaryservice.commands.commands.CreateBeneficiaryCommand;
import net.chaimae.beneficiaryservice.common.enums.PersonType;
import net.chaimae.beneficiaryservice.common.events.BeneficiaryCreatedEvent;
import net.chaimae.beneficiaryservice.common.exceptions.InvalidRibException;

import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.spring.stereotype.Aggregate;

import static org.axonframework.modelling.command.AggregateLifecycle.apply;

@Aggregate
public class BeneficiaryAggregate {

    @AggregateIdentifier
    private String id;

    private String firstName;
    private String lastName;
    private String rib;
    private PersonType personType;

    public BeneficiaryAggregate() {
    }

    @CommandHandler
    public BeneficiaryAggregate(CreateBeneficiaryCommand command) {

        // Business rule 1: RIB validation
        if (!isValidRib(command.rib())) {
            throw new InvalidRibException(
                    "Invalid RIB: RIB must contain exactly 24 digits"
            );
        }

        // Business rule 2: First name
        if (command.firstName() == null
                || command.firstName().isBlank()) {

            throw new IllegalArgumentException(
                    "First name is required"
            );
        }

        // Business rule 3: Last name
        if (command.lastName() == null
                || command.lastName().isBlank()) {

            throw new IllegalArgumentException(
                    "Last name is required"
            );
        }

        // Business rule 4: Person type
        if (command.personType() == null) {
            throw new IllegalArgumentException(
                    "Person type is required"
            );
        }

        // Publish domain event
        apply(new BeneficiaryCreatedEvent(
                command.id(),
                command.firstName(),
                command.lastName(),
                command.rib(),
                command.personType()
        ));
    }

    @EventSourcingHandler
    public void on(BeneficiaryCreatedEvent event) {

        this.id = event.id();
        this.firstName = event.firstName();
        this.lastName = event.lastName();
        this.rib = event.rib();
        this.personType = event.personType();
    }

    // Simulation of an external RIB validation REST service
    private boolean isValidRib(String rib) {
        return rib != null && rib.matches("[0-9]{24}");
    }
}