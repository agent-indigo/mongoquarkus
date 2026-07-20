package com.keyin.hynes.braden.mongoquarkus.repositories;
import com.keyin.hynes.braden.mongoquarkus.entities.Property;
import io.quarkus.mongodb.panache.PanacheMongoRepository;
import jakarta.enterprise.context.ApplicationScoped;
@ApplicationScoped
public final class PropertyRepository implements PanacheMongoRepository<Property> {}