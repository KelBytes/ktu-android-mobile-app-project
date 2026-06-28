package com.kelbytes.bookwise.auth;

public class LoginRequest {
    private String password;
    private String email;

    public String getPassword() { return password; }
    public void setPassword(String value) { this.password = value; }

    public String getEmail() { return email; }
    public void setEmail(String value) { this.email = value; }
}
