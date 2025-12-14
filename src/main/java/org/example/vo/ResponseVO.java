package org.example.vo;

public class ResponseVO {

  public ResponseVO( int status ){
    this.status = status;
  }

  public ResponseVO( Object data, int status ){
    this(status);
    this.data = data;
  }

  public ResponseVO( Object data, int status, String message ){
    this(data, status);
    this.msg = message;
  }

  public static final int SUCCESS_CODE = 0;

  public static final int FAIL_CODE = -1;

  private int status;

  private String msg;

  private Object data;

  public int getStatus() {
    return status;
  }

  public void setStatus( int status ) {
    this.status = status;
  }

  public Object getData() {
    return data;
  }

  public void setData( Object data ) {
    this.data = data;
  }

  public String getMsg() {
    return msg;
  }

  public void setMsg( String msg ) {
    this.msg = msg;
  }

  public static ResponseVO getResponseVO( int status, String message, Object data ){
    return new ResponseVO( data, status, message );
  }
}
