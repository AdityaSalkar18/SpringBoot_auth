package com.LoginRegister.example.requests;

public class LoginRequest {

    public  LoginRequest(){

    }

    public LoginRequest(String userId, String password) {
        this.userId = userId;
        Password = password;
    }


    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getPassword() {
        return Password;
    }


    public void setPassword(String password) {
        Password = password;
    }

    private String userId;

    private String Password;
}
