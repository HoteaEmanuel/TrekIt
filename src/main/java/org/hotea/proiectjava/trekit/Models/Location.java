package org.hotea.proiectjava.trekit.Models;

public class Location {
    private double latitude;
    private double longitude;
    private String name;
    private double radius;
    public Location(double latitude,double longitude)
    {
        this.latitude=latitude;
        this.longitude=longitude;
    }
    public void setRadius(double radius)
    {
        this.radius=radius;
    }
    public void setName(String name)
    {
        this.name=name;
    }
    public double getRadius(){
        return radius;
    }
    public String getName(){
        return name;
    }
    public double getLatitude(){
        return latitude;
    }
    public double getLongitude(){
        return longitude;
    }
}
