package net.chaimae.transferservice.queries.repositories;

import net.chaimae.transferservice.common.enums.TransferStatus;
import net.chaimae.transferservice.queries.entities.Transfer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TransferRepository
        extends JpaRepository<Transfer, String> {

    List<Transfer> findByStatus(TransferStatus status);

    List<Transfer> findByBeneficiaryId(String beneficiaryId);
}