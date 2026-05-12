package com.demo.credit.client;
import com.demo.credit.dto.*; import jakarta.ws.rs.*; import org.eclipse.microprofile.rest.client.inject.RegisterRestClient; import java.util.List;
@Path("/v1/risks") @RegisterRestClient(configKey="risk-api")
public interface RiskClient {
 @GET @Path("/{cedula}/score") ScoreResponse getScore(@PathParam("cedula") String cedula);
 @GET @Path("/{cedula}/debts") List<DebtResponse> getDebts(@PathParam("cedula") String cedula);
}
