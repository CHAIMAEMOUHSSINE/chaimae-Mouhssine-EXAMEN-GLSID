package net.chaimae.transferservice.queries.entities;

import jakarta.persistence.*;
import lombok.*;

import net.chaimae.transferservice.common.enums.*;

import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(name = "transfers")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Transfer {

    @Id
    private String id;

    @Column(nullable = false)
    private String beneficiaryId;

    @Column(nullable = false, length = 24)
    private String sourceRib;

    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal amount;

    private String description;

    @Column(nullable = false)
    private Instant date;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TransferType type;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TransferStatus status;
}