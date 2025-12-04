package org.hotea.proiectjava.trekit.Models;

public class Category {
    private String name;
    private String description;
    public Category(){

    }
    public Category(String name,String description)
    {
        this.name=name;
        this.description=description;
    }
    @Override
    public String toString(){
        return "Category " + name + " description: " + description;
    }
}
