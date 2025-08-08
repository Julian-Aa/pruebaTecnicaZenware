
package co.zenware.catalogo;

import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.net.URI;
import java.util.List;

@Path("/productos")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ProductoResource {

    @Inject
    ProductoService service;

    @GET
    public List<Producto> list() {
        return service.list();
    }

    @POST
    public Response create(@Valid Producto p) {
        Producto created = service.create(p);
        return Response.created(URI.create("/productos/" + created.getId())).entity(created).build();
    }

    @GET
    @Path("/{id}")
    public Producto get(@PathParam("id") Long id) {
        return service.get(id).orElseThrow(() -> new WebApplicationException("No encontrado", 404));
    }

    @DELETE
    @Path("/{id}")
    public Response delete(@PathParam("id") Long id) {
        boolean removed = service.delete(id);
        if (!removed) {
            throw new WebApplicationException("No encontrado", 404);
        }
        return Response.noContent().build();
    }
}
