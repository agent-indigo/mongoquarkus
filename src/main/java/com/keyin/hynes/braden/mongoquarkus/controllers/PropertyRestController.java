package com.keyin.hynes.braden.mongoquarkus.controllers;
import java.util.List;
import com.keyin.hynes.braden.mongoquarkus.entities.Property;
import com.keyin.hynes.braden.mongoquarkus.repositories.PropertyRepository;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
@Path("/properties")
public final class PropertyRestController {
  @Inject
  private final PropertyRepository propertyRepository = new PropertyRepository();
  @GET
  @Path("/")
  public List<Property> getAll() {
    return propertyRepository.findAll().list();
  }
}