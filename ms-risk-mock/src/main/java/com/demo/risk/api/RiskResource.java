package com.demo.risk.api;

import com.demo.risk.dto.DebtResponse;
import com.demo.risk.dto.ScoreResponse;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import java.math.BigDecimal;
import java.util.List;
import java.util.Random;
import java.util.stream.IntStream;

@Path("/v1/risks")
@Produces(MediaType.APPLICATION_JSON)
public class RiskResource {
    private final Random random = new Random();

    @GET
    @Path("/{cedula}/score")
    public ScoreResponse getScore(@PathParam("cedula") String cedula) throws InterruptedException {
        Thread.sleep(2000);
        return new ScoreResponse(cedula, random.nextInt(101));
    }

    @GET
    @Path("/{cedula}/debts")
    public List<DebtResponse> getDebts(@PathParam("cedula") String cedula) throws InterruptedException {
        Thread.sleep(1500);
        int debts = random.nextInt(4);
        return IntStream.rangeClosed(1, debts)
                .mapToObj(i -> new DebtResponse("Institucion Financiera " + i, BigDecimal.valueOf(50 + random.nextInt(451))))
                .toList();
    }
}
