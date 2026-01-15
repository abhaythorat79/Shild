package com.AgileSof.Shield.Dto;

public class ResponseDTO {

    private int code;
    private Object responseBody;
    private String massage;


    public ResponseDTO() {
    }

    public ResponseDTO(int code, Object responseBody, String massage) {
        this.code = code;
        this.responseBody = responseBody;
        this.massage = massage;
    }

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public Object getResponseBody() {
        return responseBody;
    }

    public void setResponseBody(Object responseBody) {
        this.responseBody = responseBody;
    }

    public String getMassage() {
        return massage;
    }

    public void setMassage(String massage) {
        this.massage = massage;
    }

    @Override
    public String toString() {
        return "ResponseDTO{" +
                "code=" + code +
                ", responseBody=" + responseBody +
                ", massage='" + massage + '\'' +
                '}';
    }
}

