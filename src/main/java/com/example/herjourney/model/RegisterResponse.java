package com.example.herjourney.model;

import java.util.List;

public class RegisterResponse {

private String token;
private List<User> user;

    public RegisterResponse() {
    }

    public RegisterResponse(String token, List<User> user) {
        this.token = token;
        this.user = user;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public List<User> getUser() {
        return user;
    }

    public void setUser(List<User> user) {
        this.user = user;
    }
}
