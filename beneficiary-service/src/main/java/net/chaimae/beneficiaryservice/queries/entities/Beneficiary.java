package net.chaimae.beneficiaryservice.queries.entities;

import jakarta.persistence.*;
import lombok.*;
import net.chaimae.beneficiaryservice.common.enums.PersonType;

@Entity
@Table(name = "beneficiaries")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Beneficiary {

    @Id
    private String id;

    @Column(nullable = false)
    private String firstName;

    @Column(nullable = false)
    private String lastName;

    @Column(nullable = false, length = 24)
    private String rib;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PersonType personType;
}