package com.keyin.hynes.braden.mongoquarkus.abstracts;
import java.time.Instant;
import org.bson.codecs.pojo.annotations.BsonId;
import org.bson.types.ObjectId;
import io.quarkus.mongodb.panache.PanacheMongoEntityBase;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public abstract class EntityBase extends PanacheMongoEntityBase {
  @BsonId
  private final ObjectId id = new ObjectId();
  private final Instant createdAt = Instant.now();
  private Instant updatedAt = Instant.now();
  @Override
  public void update() {
    updatedAt = Instant.now();
    super.update();
  }
}