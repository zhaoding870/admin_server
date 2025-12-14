package org.example.entity;

import java.io.Serializable;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;


@Document("category")
public class Category implements Serializable {

  @Id
  private String _id;

  private String name;

  private String parentId;

  public String get_id() {
    return _id;
  }

  public void set_id( String _id ) {
    this._id = _id;
  }

  public String getParentId() {
    return parentId;
  }

  public void setParentId( String parentId ) {
    this.parentId = parentId;
  }

  public String getName() {
    return name;
  }

  public void setName( String name ) {
    this.name = name;
  }
}
