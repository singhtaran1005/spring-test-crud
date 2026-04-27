package com.restrausearch.restrausearch;

public class UserModel {

        private String id;
        private String user;
        private String email;
        private Long phone;


    public String getId() {
        return id;
    }

    public UserModel(String id, String user, String email, Long phone) {
        this.id = id;
        this.user = user;
        this.email = email;
        this.phone = phone;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUser() {
        return user;
    }

    public void setUser(String user) {
        this.user = user;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Long getPhone() {
        return phone;
    }

    public void setPhone(Long phone) {
        this.phone = phone;
    }
}
