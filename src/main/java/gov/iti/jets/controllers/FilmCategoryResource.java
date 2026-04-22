package gov.iti.jets.controllers;

import gov.iti.jets.dto.Dtos;
import gov.iti.jets.service.FilmCategoryService;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/film-categories")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class FilmCategoryResource {

    private final FilmCategoryService service = new FilmCategoryService();

    @GET
    public Response getAll() {
        return Response.ok(service.findAll()).build();
    }

    @GET
    @Path("{filmId}/{categoryId}")
    public Response getById(@PathParam("filmId") Integer filmId, @PathParam("categoryId") Integer categoryId) {
        return service.findById(new gov.iti.jets.model.FilmCategoryId(filmId, categoryId))
                .map(Response::ok)
                .map(Response.ResponseBuilder::build)
                .orElseGet(() -> Response.status(Response.Status.NOT_FOUND).build());
    }

    @POST
    public Response create(@Valid Dtos.FilmCategoryDto dto) {
        return Response.status(Response.Status.CREATED).entity(service.create(dto)).build();
    }

    @PUT
    @Path("{filmId}/{categoryId}")
    public Response update(@PathParam("filmId") Integer filmId,
                           @PathParam("categoryId") Integer categoryId,
                           @Valid Dtos.FilmCategoryDto dto) {
        return service.findById(new gov.iti.jets.model.FilmCategoryId(filmId, categoryId))
                .map(existing -> {
                    dto.setFilmId(filmId);
                    dto.setCategoryId(categoryId);
                    return Response.ok(service.update(new gov.iti.jets.model.FilmCategoryId(filmId, categoryId), dto)).build();
                })
                .orElseGet(() -> Response.status(Response.Status.NOT_FOUND).build());
    }

    @DELETE
    @Path("{filmId}/{categoryId}")
    public Response delete(@PathParam("filmId") Integer filmId, @PathParam("categoryId") Integer categoryId) {
        return service.deleteById(new gov.iti.jets.model.FilmCategoryId(filmId, categoryId))
                ? Response.noContent().build()
                : Response.status(Response.Status.NOT_FOUND).build();
    }
}
