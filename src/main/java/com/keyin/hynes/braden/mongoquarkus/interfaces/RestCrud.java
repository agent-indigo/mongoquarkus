package com.keyin.hynes.braden.mongoquarkus.interfaces;
import java.util.List;
import org.bson.types.ObjectId;
public interface RestCrud<Entity> {
  List<Entity> getAll();
  Entity getOne(final ObjectId id);
  Entity add(final Entity entity);
  Entity edit(
    final ObjectId id,
    final Entity changes
  );
  Boolean delete(final ObjectId id);
}