package com.AgileSof.Shield.Dto;

public class ResponseErrorDTO {


    private String fieldName;
    private String errorMassage;

    public String getFieldName() {
        return fieldName;
    }

    public void setFieldName(String fieldName) {
        this.fieldName = fieldName;
    }

    public String getErrorMassage() {
        return errorMassage;
    }

    public void setErrorMassage(String errorMassage) {
        this.errorMassage = errorMassage;
    }

    public ResponseErrorDTO(String fieldName, String errorMassage) {
        this.fieldName = fieldName;
        this.errorMassage = errorMassage;
    }

    public ResponseErrorDTO() {
    }

    @Override
    public String toString() {
        return "ResponseErrorDTO{" +
                "fieldName='" + fieldName + '\'' +
                ", errorMassage='" + errorMassage + '\'' +
                '}';
    }
}
