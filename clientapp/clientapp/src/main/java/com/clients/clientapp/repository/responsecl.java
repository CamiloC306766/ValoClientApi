package com.clients.clientapp.repository;

public class responsecl {
    private Boolean status;
    private String message;
    private Long code;
    private Object data;

    public responsecl() {}

    public responsecl(Boolean status, String message,Long code, Object data) {
        this.status = status;
        this.message = message;
        this.code = code;
        this.data = data;
    }

    public Boolean getStatus() { return status; }
    public void setStatus(Boolean status) { this.status = status; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public Long getCode() { return code; }
    public void setCode(Object data) { this.code = code; }

    public Object getData() { return data; }
    public void setData(Object data) { this.data = data; }
}
