package com.demo.credit.api;
import com.demo.credit.dto.*; import com.demo.credit.service.CreditEvaluationService; import jakarta.inject.Inject; import jakarta.ws.rs.*; import jakarta.ws.rs.core.MediaType; import java.util.List;
@Path("/v1/credit-evaluations") @Produces(MediaType.APPLICATION_JSON) @Consumes(MediaType.APPLICATION_JSON)
public class CreditEvaluationResource {
 @Inject CreditEvaluationService service;
 @POST public CreditEvaluationResponse evaluate(CreditEvaluationRequest request){ return service.evaluate(request); }
 @GET public List<CreditEvaluationResponse> findAll(){ return service.findAll(); }
 @GET @Path("/{id}") public CreditEvaluationResponse findById(@PathParam("id") Long id){ return service.findById(id); }
}
