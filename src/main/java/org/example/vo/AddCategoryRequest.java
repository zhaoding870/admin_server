package org.example.vo;

import java.io.Serializable;


public class AddCategoryRequest implements Serializable {

  private String categoryName;

  private String parentId;

  public String getCategoryName() {
    return categoryName;
  }

  public void setCategoryName( String categoryName ) {
    this.categoryName = categoryName;
  }

  public String getParentId() {
    return parentId;
  }

  public void setParentId( String parentId ) {
    this.parentId = parentId;
  }
}
