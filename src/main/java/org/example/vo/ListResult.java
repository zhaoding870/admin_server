package org.example.vo;

import java.io.Serializable;
import java.util.List;


public class ListResult<T> implements Serializable {

  private int total;

  private List<T> list;

  public int getTotal() {
    return total;
  }

  public void setTotal( int total ) {
    this.total = total;
  }

  public List getList() {
    return list;
  }

  public void setList( List list ) {
    this.list = list;
  }
}
