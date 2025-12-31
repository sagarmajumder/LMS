package com.demo.lms.persistence.entity;

import jakarta.persistence.*;


@Entity
@Table(name = "members")
public class User {
    @Id
    @Column(name="membership_id")
    private String userid;

    @Column(name="name",nullable = false)
    private String username;

    @Column(name="password",nullable = false)
    private String password;

    @Column(name = "email", nullable = false)
    private String email;

    @Column(name="status",nullable = false)
    private String status;


    public String getUserid() {
        return userid;
    }

    public void setUserid(String userid) {
        this.userid = userid;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }
}

