package gov.iti.jets.controllers;

import gov.iti.jets.dto.Dtos;
import gov.iti.jets.service.FilmActorService;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/film-actors")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class FilmActorResource {

    private final FilmActorService service = new FilmActorService();

    @GET
    public Response getAll() {
        return Response.ok(service.findAll()).build();
    }

    @GET
    @Path("{actorId}/{filmId}")
    public Response getById(@PathParam("actorId") Integer actorId, @PathParam("filmId") Integer filmId) {
        return service.findById(new gov.iti.jets.model.FilmActorId(actorId, filmId))
                .map(Response::ok)
                .map(Response.ResponseBuilder::build)
                .orElseGet(() -> Response.status(Response.Status.NOT_FOUND).build());
    }

    @POST
    public Response create(@Valid Dtos.FilmActorDto dto) {
        return Response.status(Response.Status.CREATED).entity(service.create(dto)).build();
    }

    @PUT
    @Path("{actorId}/{filmId}")
    public Response update(@PathParam("actorId") Integer actorId,
                           @PathParam("filmId") Integer filmId,
                           @Valid Dtos.FilmActorDto dto) {
        return service.findById(new gov.iti.jets.model.FilmActorId(actorId, filmId))
                .map(existing -> {
                    dto.setActorId(actorId);
                    dto.setFilmId(filmId);
                    return Response.ok(service.update(new gov.iti.jets.model.FilmActorId(actorId, filmId), dto)).build();
                })
                .orElseGet(() -> Response.status(Response.Status.NOT_FOUND).build());
    }

    @DELETE
    @Path("{actorId}/{filmId}")
    public Response delete(@PathParam("actorId") Integer actorId, @PathParam("filmId") Integer filmId) {
        return service.deleteById(new gov.iti.jets.model.FilmActorId(actorId, filmId))
                ? Response.noContent().build()
                : Response.status(Response.Status.NOT_FOUND).build();
    }
}
