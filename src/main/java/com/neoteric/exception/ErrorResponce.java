package com.neoteric.exception;

public class ErrorResponce {
    private String code;
    private String message;
    private String timestamp;


    public ErrorResponce(String code, String message, String timrestamp) {
        this.code = code;
        this.message = message;
        this.timestamp = timrestamp;

    }
    public String getCode(){
        return code;
    }
    public String getMessage(){
        return message;
    }
    public String getTimrestamp(){
        return timestamp;
    }



}
