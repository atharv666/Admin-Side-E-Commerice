package com.AEC.Admin_E_Comm_Proj.Model;


import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonFormat.Shape;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Product {
    @Id
    private int id;
    private String name;
    private String description;
    private int quantity;

    @JsonFormat(shape = Shape.STRING, pattern = "dd-MM-yyyy")
    private LocalDate releasedate;
    private double price;

    public int getId(){
        return id;
    }

    public String getName(){
        return name;
    }

    public String getDescription(){
        return description;
    }

    public int getQuantity(){
        return quantity;
    }

    public LocalDate getReleasedate(){
        return releasedate;
    }

    public double getPrice(){
        return price;
    }

    public void setId(int id){
        this.id = id;
    }

    public void setName(String n){
        this.name = n;
    }

    public void setDescription(String d){
        this.description = d;
    }

    public void setQuantity(int q){
        this.quantity = q;
    }

    public void setReleasedate(LocalDate d){
        this.releasedate = d;
    }

    public void setPrice(double p){
        this.price = p;
    }
}
