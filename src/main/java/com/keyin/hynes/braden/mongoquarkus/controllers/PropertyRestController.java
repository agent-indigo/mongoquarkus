package com.keyin.hynes.braden.mongoquarkus.controllers;
import java.util.List;
import org.bson.types.ObjectId;
import com.keyin.hynes.braden.mongoquarkus.entities.Property;
import com.keyin.hynes.braden.mongoquarkus.interfaces.RestCrud;
import com.keyin.hynes.braden.mongoquarkus.repositories.PropertyRepository;
import jakarta.inject.Inject;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.PATCH;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
@Path("/properties")
@Produces(MediaType.APPLICATION_JSON)
public final class PropertyRestController implements RestCrud<Property, ObjectId> {
  @Inject
  private final PropertyRepository propertyRepository = new PropertyRepository();
  private Property target;
  @GET
  @Override
  public List<Property> getAll() {
    return propertyRepository.findAll().list();
  }
  @GET
  @Override
  @Path("/{id}")
  public Property getOne(@PathParam("id") final ObjectId id) {
    return propertyRepository.findById(id);
  }
  @Override
  @POST
  public Property add(Property post) {
    propertyRepository.persist(post);
    return post;
  }
  @Override
  @PATCH
  @Path("/{id}")
  public Property edit(
    @PathParam("id") final ObjectId id,
    final Property changes
  ) {
    target = propertyRepository.findById(id);
    if (changes.getName() != null) target.setName(changes.getName());
    if (changes.getType() != null) target.setType(changes.getType());
    if (changes.getDescription() != null) target.setDescription(changes.getDescription());
    if (changes.getLocation().getStreet() != null) target.getLocation().setStreet(changes.getLocation().getStreet());
    if (changes.getLocation().getCity() != null) target.getLocation().setCity(changes.getLocation().getCity());
    if (changes.getLocation().getState() != null) target.getLocation().setState(changes.getLocation().getState());
    if (changes.getLocation().getZipcode() != null) target.getLocation().setZipcode(changes.getLocation().getZipcode());
    if (changes.getBeds() != null) target.setBeds(changes.getBeds());
    if (changes.getBaths() != null) target.setBaths(changes.getBaths());
    if (changes.getSquare_feet() != null) target.setSquare_feet(changes.getSquare_feet());
    if (changes.getAmenities() != null) target.setAmenities(changes.getAmenities());
    if (changes.getRates().getNightly() != null) target.getRates().setNightly(changes.getRates().getNightly());
    if (changes.getRates().getWeekly() != null) target.getRates().setWeekly(changes.getRates().getWeekly());
    if (changes.getRates().getMonthly() != null) target.getRates().setMonthly(changes.getRates().getMonthly());
    if (changes.getSeller_info().getName() != null) target.getSeller_info().setName(changes.getSeller_info().getName());
    if (changes.getSeller_info().getEmail() != null) target.getSeller_info().setEmail(changes.getSeller_info().getEmail());
    if (changes.getSeller_info().getPhone() != null) target.getSeller_info().setPhone(changes.getSeller_info().getPhone());
    if (changes.getImages() != null) target.setImages(changes.getImages());
    if (changes.getImageIds() != null) target.setImageIds(changes.getImageIds());
    if (changes.getIs_featured() != null) target.setIs_featured(changes.getIs_featured());
    propertyRepository.update(target);
    return target;
  }
  @DELETE
  @Override
  @Path("/{id}")
  public Boolean delete(@PathParam("id") final ObjectId id) {
    return propertyRepository.deleteById(id);
  }
}