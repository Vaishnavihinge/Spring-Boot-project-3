package com.userapi.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class UserDTO {

    @NotBlank(message = "Name is required")
    private String name;

    @Email(message="Invalid mail")
    private String Email;

    @NotBlank(message = "City is required")
    private String city;

    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name=name;
    }

    public String getCity(){
        return city;
    }
    public void setCity(String city){
        this.city=city;
    }

    public String getEmail(){
        return Email;
    }
    public void setEmail(String Email){
        this.Email=Email;
    }
}
