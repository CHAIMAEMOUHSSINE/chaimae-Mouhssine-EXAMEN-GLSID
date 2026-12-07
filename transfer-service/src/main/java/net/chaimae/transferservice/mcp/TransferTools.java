package net.chaimae.transferservice.mcp;

import lombok.RequiredArgsConstructor;

import net.chaimae.transferservice.common.enums.TransferStatus;
import net.chaimae.transferservice.queries.entities.Transfer;
import net.chaimae.transferservice.queries.queries.*;

import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.TimeUnit;

@Service
@RequiredArgsConstructor
public class TransferTools {

    private final QueryGateway queryGateway;

    @Tool(description = """
            Retrieve all bank transfers registered
            in the banking application.
            """)
    public List<Transfer> getAllTransfers() {

        return queryGateway.query(
                new GetAllTransfersQuery(),
                ResponseTypes.multipleInstancesOf(Transfer.class)
        ).orTimeout(10, TimeUnit.SECONDS).join();
    }

    @Tool(description = """
            Retrieve the details of a specific bank
            transfer using its unique identifier.
            """)
    public Transfer getTransferById(

            @ToolParam(description = "Unique transfer identifier")
            String id) {

        return queryGateway.query(
                new GetTransferByIdQuery(id),
                ResponseTypes.instanceOf(Transfer.class)
        ).orTimeout(10, TimeUnit.SECONDS).join();
    }

    @Tool(description = """
            Retrieve bank transfers filtered by status.
            Available statuses are PENDING, EXECUTED,
            REJECTED and CANCELED.
            """)
    public List<Transfer> getTransfersByStatus(

            @ToolParam(description = "Transfer status")
            TransferStatus status) {

        return queryGateway.query(
                new GetTransfersByStatusQuery(status),
                ResponseTypes.multipleInstancesOf(Transfer.class)
        ).orTimeout(10, TimeUnit.SECONDS).join();
    }

    @Tool(description = """
            Calculate the total amount in Moroccan dirhams
            of all executed bank transfers.
            """)
    public java.math.BigDecimal getTotalExecutedTransfers() {

        return getTransfersByStatus(TransferStatus.EXECUTED)
                .stream()
                .map(Transfer::getAmount)
                .reduce(
                        java.math.BigDecimal.ZERO,
                        java.math.BigDecimal::add
                );
    }
}