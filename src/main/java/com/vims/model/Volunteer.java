package com.vims.model;

public class Volunteer {


    private int id ;

    private String name ;

    private String email ;

    private String phone ;

    private String availability ;

    private String skills ;


    public Volunteer(int id , String name , String email , String phone , String availability , String skills){
        this.id = id ;
        this.name = name ;
        this.email = email ;
        this.phone = phone ;
        this.availability = availability ;
        this.skills = skills ;

    }

    public int getId() {
        return id;
    }


    public String getName() {
        return name;
    }


    public String getEmail(){
        return email ;
    }

    public String getPhone(){
        return phone ;
    }

    public String getAvailability(){
        return availability ;
    }

    public String getSkills(){
        return skills ;

    }


    public void setId(int id){
        this.id = id ;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email){
        this.email = email ;
    }

    public void setPhone(String phone){
        this.phone = phone ;
    }

    public void setAvailability(String availability){
        this.availability = availability ;
    }

    public void setSkills(String skills){
        this.skills = skills ;
    }

    @Override
    public String toString(){
        return "Volunteer{"+ "id = "+id+ ", name = '" +name+ "'" +", email = '"+email+"'" +", phone = '"+ phone+"'" +", availability = '"+availability+"'" +", skills = '"+skills+"'" + " }"  ;
    }
}
