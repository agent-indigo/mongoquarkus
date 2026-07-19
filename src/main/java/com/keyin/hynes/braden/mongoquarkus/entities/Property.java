package com.keyin.hynes.braden.mongoquarkus.entities;
import org.bson.types.ObjectId;
import com.keyin.hynes.braden.mongoquarkus.fields.PropertyContact;
import com.keyin.hynes.braden.mongoquarkus.fields.PropertyLocation;
import com.keyin.hynes.braden.mongoquarkus.fields.PropertyRates;
import io.quarkus.mongodb.panache.PanacheMongoEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class Property extends PanacheMongoEntity {
  private final ObjectId owner;
  private String name;
  private String type;
  private String description;
  private PropertyLocation location;
  private Integer beds;
  private Integer baths;
  private Integer square_feet;
  private String[] amenities;
  private PropertyRates rates;
  private PropertyContact seller_info;
  private String[] images;
  private String[] imageIds;
  private Boolean is_featured;
}