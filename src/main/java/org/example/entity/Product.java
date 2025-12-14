package org.example.entity;

import java.io.Serializable;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;


@Document("product")
public class Product implements Serializable {

  @Id
  private String _id;

  private String name;

  private String desc;

  private double price;

  private int status;

  public String get_id() {
    return _id;
  }

  public void set_id( String _id ) {
    this._id = _id;
  }

  public String getName() {
    return name;
  }

  public void setName( String name ) {
    this.name = name;
  }

  public String getDesc() {
    return desc;
  }

  public void setDesc( String desc ) {
    this.desc = desc;
  }

  public double getPrice() {
    return price;
  }

  public void setPrice( double price ) {
    this.price = price;
  }

  public int getStatus() {
    return status;
  }

  public void setStatus( int status ) {
    this.status = status;
  }
}
