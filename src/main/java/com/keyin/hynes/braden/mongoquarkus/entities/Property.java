package com.keyin.hynes.braden.mongoquarkus.entities;
import java.util.Set;
import org.bson.types.ObjectId;
import com.keyin.hynes.braden.mongoquarkus.fields.PropertyContact;
import com.keyin.hynes.braden.mongoquarkus.fields.PropertyLocation;
import com.keyin.hynes.braden.mongoquarkus.fields.PropertyRates;
import io.quarkus.mongodb.panache.PanacheMongoEntity;
import io.quarkus.mongodb.panache.common.MongoEntity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = true)
@MongoEntity(collection = "properties")
@NoArgsConstructor
@ToString(callSuper = true)
public final class Property extends PanacheMongoEntity {
  private ObjectId owner;
  private String name;
  private String type;
  private String description;
  private PropertyLocation location;
  private Integer beds;
  private Integer baths;
  private Integer square_feet;
  private Set<String> amenities;
  private PropertyRates rates;
  private PropertyContact seller_info;
  private Set<String> images;
  private Set<String> imageIds;
  private Boolean is_featured;
}