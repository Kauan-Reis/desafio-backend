package br.com.medfutura.infrastructure.rest;

import br.com.medfutura.application.dto.PessoaRequest;
import br.com.medfutura.application.port.in.*;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Path("/pessoas")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class PessoaResource {

    private final CreatePessoaUseCase createPessoaUseCase;
    private final FindByIdPessoaUseCase findByIdPessoaUseCase;
    private final SearchPessoaUseCase searchPessoaUseCase;
    private final UpdatePessoaUseCase updatePessoaUseCase;
    private final DeletePessoaUseCase deletePessoaUseCase;

    @POST
    public Response create(PessoaRequest request) {
        var response = createPessoaUseCase.create(request);
        return Response.status(Response.Status.CREATED).entity(response).build();
    }

    @GET
    @Path("/{id}")
    public Response findById(@PathParam("id") Long id) {
        return Response.ok(findByIdPessoaUseCase.execute(id)).build();
    }

    @GET
    public Response search(@QueryParam("t") String term) {
        return Response.ok(searchPessoaUseCase.search(term)).build();
    }

    @PUT
    @Path("/{id}")
    public Response update(@PathParam("id") Long id, PessoaRequest request) {
        return Response.ok(updatePessoaUseCase.update(id, request)).build();
    }

    @DELETE
    @Path("/{id}")
    public Response delete(@PathParam("id") Long id) {
        deletePessoaUseCase.delete(id);
        return Response.noContent().build();
    }
}
