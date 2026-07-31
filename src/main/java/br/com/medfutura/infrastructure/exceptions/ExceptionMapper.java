package br.com.medfutura.infrastructure.exceptions;

import br.com.medfutura.application.exceptions.BadRequestException;
import br.com.medfutura.application.exceptions.NotFoundException;
import br.com.medfutura.application.exceptions.ValidationException;
import io.quarkus.logging.Log;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.Provider;
import org.jboss.resteasy.reactive.server.ServerExceptionMapper;

@Provider
public class ExceptionMapper {

    @ServerExceptionMapper
    public Response mapValidation(ValidationException ex) {
        Log.error(ex.getMessage(), ex);
        return Response.status(422).entity(ex.getMessage()).build();
    }

    @ServerExceptionMapper
    public Response mapNotFound(NotFoundException ex) {
        Log.error(ex.getMessage(), ex);
        return Response.status(Response.Status.NOT_FOUND).entity(ex.getMessage()).build();
    }

    @ServerExceptionMapper
    public Response mapBadRequest(BadRequestException ex) {
        Log.error(ex.getMessage(), ex);
        return Response.status(Response.Status.BAD_REQUEST).entity(ex.getMessage()).build();
    }

    @ServerExceptionMapper
    public Response mapUnexpected(Throwable ex) {
        Log.error(ex);
        return Response.status(Response.Status.BAD_REQUEST).entity("Requisição inválida.").build();
    }
}
