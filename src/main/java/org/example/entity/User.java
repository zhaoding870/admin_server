package org.example.entity;

import java.io.Serializable;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;


/**
 * 用户实体
 */
@Document("users")
public class User implements Serializable {

  @Id
  private String _id;

  private String username;

  private String password;

  private int age;

  public String get_id() {
    return _id;
  }

  public void set_id( String _id ) {
    this._id = _id;
  }

  public String getUsername() {
    return username;
  }

  public void setUsername( String username ) {
    this.username = username;
  }

  public String getPassword() {
    return password;
  }

  public void setPassword( String password ) {
    this.password = password;
  }

  public int getAge() {
    return age;
  }

  public void setAge( int age ) {
    this.age = age;
  }
}
