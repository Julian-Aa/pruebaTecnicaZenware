
package co.zenware.catalogo;

import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider
public class WebAppExceptionMapper implements ExceptionMapper<WebApplicationException> {
    @Override
    public Response toResponse(WebApplicationException e) {
        int status = e.getResponse() != null ? e.getResponse().getStatus() : 500;
        String msg = e.getMessage() != null ? e.getMessage() : "Error";
        if (status == 404) {
            return Response.status(404).entity(new ErrorResponse(404, "No encontrado")).build();
        }
        return Response.status(status).entity(new ErrorResponse(status, msg)).build();
    }
}
