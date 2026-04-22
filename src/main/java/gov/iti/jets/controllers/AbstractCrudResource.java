package gov.iti.jets.controllers;

import gov.iti.jets.service.CrudService;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;

@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public abstract class AbstractCrudResource<D> {

    private final CrudService<D, Integer> service;

    protected AbstractCrudResource(CrudService<D, Integer> service) {
        this.service = service;
    }

    @GET
    public Response getAll() {
        return Response.ok(service.findAll()).build();
    }

    @GET
    @Path("{id}")
    public Response getById(@PathParam("id") Integer id) {
        return service.findById(id)
                .map(dto -> Response.ok(dto).build())
                .orElseGet(() -> Response.status(Response.Status.NOT_FOUND).build());
    }

    @POST
    public Response create(@Valid D dto, @Context UriInfo uriInfo) {
        D created = service.create(dto);
        return Response.created(uriInfo.getAbsolutePath()).entity(created).build();
    }

    @PUT
    @Path("{id}")
    public Response update(@PathParam("id") Integer id, @Valid D dto) {
        return service.findById(id)
                .map(existing -> Response.ok(service.update(id, dto)).build())
                .orElseGet(() -> Response.status(Response.Status.NOT_FOUND).build());
    }

    @DELETE
    @Path("{id}")
    public Response delete(@PathParam("id") Integer id) {
        return service.deleteById(id)
                ? Response.noContent().build()
                : Response.status(Response.Status.NOT_FOUND).build();
    }
}
