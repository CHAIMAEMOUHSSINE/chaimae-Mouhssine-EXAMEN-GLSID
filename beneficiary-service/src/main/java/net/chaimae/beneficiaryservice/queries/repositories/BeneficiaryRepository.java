package net.chaimae.beneficiaryservice.queries.repositories;

import net.chaimae.beneficiaryservice.queries.entities.Beneficiary;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BeneficiaryRepository
        extends JpaRepository<Beneficiary, String> {
}