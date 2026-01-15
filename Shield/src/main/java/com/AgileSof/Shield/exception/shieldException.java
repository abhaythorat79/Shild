package com.AgileSof.Shield.exception;

import com.AgileSof.Shield.Dto.ResponseErrorDTO;
import org.springframework.http.HttpStatus;

import java.util.List;

public class shieldException extends RuntimeException{

    private int code;

    private List<ResponseErrorDTO> responseErrorDtoList;

    private String message;

    public shieldException(int code, List<ResponseErrorDTO> responseErrorDtoList, String message) {
        this.code = code;
        this.responseErrorDtoList = responseErrorDtoList;
        this.message = message;
    }

    public shieldException(HttpStatus code,String message){
        this.code=code.value();
        this.message=message;
    }

    public shieldException(HttpStatus code, List<ResponseErrorDTO> responseErrorDTOList, String massage) {
        this.code = code.value();
        this.responseErrorDtoList = responseErrorDTOList;
        this.message = massage;
    }

    public shieldException(String message, int code, List<ResponseErrorDTO> responseErrorDtoList, String message1) {
        super(message);
        this.code = code;
        this.responseErrorDtoList = responseErrorDtoList;
        this.message = message1;
    }

    public shieldException(String message, Throwable cause, int code, List<ResponseErrorDTO> responseErrorDtoList, String message1) {
        super(message, cause);
        this.code = code;
        this.responseErrorDtoList = responseErrorDtoList;
        this.message = message1;
    }

    public shieldException(Throwable cause, int code, List<ResponseErrorDTO> responseErrorDtoList, String message) {
        super(cause);
        this.code = code;
        this.responseErrorDtoList = responseErrorDtoList;
        this.message = message;
    }

    public shieldException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace, int code, List<ResponseErrorDTO> responseErrorDtoList, String message1) {
        super(message, cause, enableSuppression, writableStackTrace);
        this.code = code;
        this.responseErrorDtoList = responseErrorDtoList;
        this.message = message1;
    }


    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public List<ResponseErrorDTO> getResponseErrorDtoList() {
        return responseErrorDtoList;
    }

    public void setResponseErrorDtoList(List<ResponseErrorDTO> responseErrorDtoList) {
        this.responseErrorDtoList = responseErrorDtoList;
    }

    @Override
    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public shieldException() {
    }

    @Override
    public String toString() {
        return "shieldException{" +
                "code=" + code +
                ", responseErrorDtoList=" + responseErrorDtoList +
                ", message='" + message + '\'' +
                '}';
    }
}
