package com.example.emailconfirm;

public class User {
    private String srNo;
    private String username;
    private String email1;
    private String email2;
    private String confirmedEmail;
    
    // Default constructor
    public User() {}
    
    public User(String srNo, String username, String email1, String email2) {
        this.srNo = srNo;
        this.username = username;
        this.email1 = email1;
        this.email2 = email2;
    }

    public String getSrNo() { return srNo; }
    public void setSrNo(String srNo) { this.srNo = srNo; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getEmail1() { return email1; }
    public void setEmail1(String email1) { this.email1 = email1; }

    public String getEmail2() { return email2; }
    public void setEmail2(String email2) { this.email2 = email2; }

    public String getConfirmedEmail() { return confirmedEmail; }
    public void setConfirmedEmail(String confirmedEmail) { this.confirmedEmail = confirmedEmail; }
    
    @Override
    public String toString() {
        return "User{" +
                "username='" + username + '\'' +
                ", email1='" + email1 + '\'' +
                ", email2='" + email2 + '\'' +
                '}';
    }
}
