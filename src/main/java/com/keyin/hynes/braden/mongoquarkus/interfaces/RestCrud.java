package com.keyin.hynes.braden.mongoquarkus.interfaces;
import java.util.List;
public interface RestCrud<Entity, Id> {
  List<Entity> getAll();
  Entity getOne(final Id id);
  Entity add(final Entity entity);
  Entity edit(
    final Id id,
    final Entity changes
  );
  Boolean delete(final Id id);
}