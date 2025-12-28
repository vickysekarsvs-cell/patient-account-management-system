package com.examly.springapp.model;

import jakarta.persistence.*;

@Entity
public class AccountStatusLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String action;

    public AccountStatusLog(){}

    public Long getId(){return id;}
    public void setId(Long id){this.id=id;}

    public String getAction(){return action;}
    public void setAction(String action){this.action=action;}
}
