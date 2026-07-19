package com.keyin.hynes.braden.mongoquarkus.controllers;
import com.keyin.hynes.braden.mongoquarkus.repositories.PropertyRepository;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.core.Response;
@Path("/properties")
public class PropertyRestController {
  @Inject
  private final PropertyRepository propertyRepository = new PropertyRepository();
  @GET
  @Path("/")
  public Response getAll() {
    return Response.ok(propertyRepository.findAll()).build();
  }
}