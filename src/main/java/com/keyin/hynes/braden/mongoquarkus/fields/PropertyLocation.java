package com.keyin.hynes.braden.mongoquarkus.fields;
import lombok.Data;
@Data
public final class PropertyLocation {
  private String street;
  private String city;
  private String state;
  private Integer zipcode;
}