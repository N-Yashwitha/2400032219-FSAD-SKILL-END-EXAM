package com.klef.fsad.exam.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

import java.time.LocalDate;

@Entity
public class Hotel
{
    @Id
    private int hotelId;

    private String name;

    private LocalDate date;

    private String status;

    private String location;

    private double rating;

    public Hotel()
    {
        
    }
    public Hotel(int hotelId,
                 String name,
                 LocalDate date,
                 String status,
                 String location,
                 double rating)
    {
        this.hotelId = hotelId;
        this.name = name;
        this.date = date;
        this.status = status;
        this.location = location;
        this.rating = rating;
    }

    public int getHotelId()
    {
        return hotelId;
    }

    public void setHotelId(int hotelId)
    {
        this.hotelId = hotelId;
    }

    public String getName()
    {
        return name;
    }

    public void setName(String name)
    {
        this.name = name;
    }

    public LocalDate getDate()
    {
        return date;
    }

    public void setDate(LocalDate date)
    {
        this.date = date;
    }

    public String getStatus()
    {
        return status;
    }

    public void setStatus(String status)
    {
        this.status = status;
    }

    public String getLocation()
    {
        return location;
    }

    public void setLocation(String location)
    {
        this.location = location;
    }

    public double getRating()
    {
        return rating;
    }

    public void setRating(double rating)
    {
        this.rating = rating;
    }
}