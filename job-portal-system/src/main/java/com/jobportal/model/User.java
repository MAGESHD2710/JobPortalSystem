package com.jobportal.model;

public class User {

    private int id;
    private String name;
    private String email;
    private String password;
    private String role;
    private String skills;

    public User(){}

    public User(String name,String email,String password,String role,String skills){
        this.name=name;
        this.email=email;
        this.password=password;
        this.role=role;
        this.skills=skills;
    }

    public int getId(){ return id; }
    public String getName(){ return name; }
    public String getEmail(){ return email; }
    public String getPassword(){ return password; }
    public String getRole(){ return role; }
    public String getSkills(){ return skills; }

    public void setId(int id){ this.id=id; }
}