package com.keyin.hynes.braden.mongoquarkus.entities;
import java.util.Set;
import org.bson.types.ObjectId;
import com.keyin.hynes.braden.mongoquarkus.abstracts.EntityBase;
import com.keyin.hynes.braden.mongoquarkus.fields.PropertyContact;
import com.keyin.hynes.braden.mongoquarkus.fields.PropertyLocation;
import com.keyin.hynes.braden.mongoquarkus.fields.PropertyRates;
import com.mongodb.lang.NonNull;
import io.quarkus.mongodb.panache.common.MongoEntity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.ToString;
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = true)
@MongoEntity(collection = "properties")
@NoArgsConstructor
@RequiredArgsConstructor
@ToString(callSuper = true)
public final class Property extends EntityBase {
  @NonNull
  private ObjectId owner;
  @NonNull
  private String name;
  @NonNull
  private String type;
  @NonNull
  private String description;
  @NonNull
  private PropertyLocation location;
  @NonNull
  private Integer beds;
  @NonNull
  private Integer baths;
  @NonNull
  private Integer square_feet;
  @NonNull
  private Set<String> amenities;
  @NonNull
  private PropertyRates rates;
  @NonNull
  private PropertyContact seller_info;
  @NonNull
  private Set<String> images;
  @NonNull
  private Set<String> imageIds;
  @NonNull
  private Boolean is_featured = false;
}