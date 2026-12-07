package net.chaimae.beneficiaryservice.mcp;

import lombok.RequiredArgsConstructor;

import net.chaimae.beneficiaryservice.queries.entities.Beneficiary;
import net.chaimae.beneficiaryservice.queries.queries.*;

import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.TimeUnit;

@Service
@RequiredArgsConstructor
public class BeneficiaryTools {

    private final QueryGateway queryGateway;

    @Tool(description = """
            Retrieve the list of all beneficiaries
            registered in the banking application.
            """)
    public List<Beneficiary> getAllBeneficiaries() {

        return queryGateway.query(
                new GetAllBeneficiariesQuery(),
                ResponseTypes.multipleInstancesOf(Beneficiary.class)
        ).orTimeout(10, TimeUnit.SECONDS).join();
    }

    @Tool(description = """
            Retrieve information about a beneficiary
            using its unique identifier.
            """)
    public Beneficiary getBeneficiaryById(

            @ToolParam(description = "Unique beneficiary identifier")
            String id) {

        return queryGateway.query(
                new GetBeneficiaryByIdQuery(id),
                ResponseTypes.instanceOf(Beneficiary.class)
        ).orTimeout(10, TimeUnit.SECONDS).join();
    }
}