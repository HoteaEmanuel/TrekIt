package org.hotea.proiectjava.trekit.Models;

/**
 * Entitate
 * Reprezintă o regiune geografică referitoare la un traseu
 * Conține informații: id, nume
 */
public class Region {
    private int id;
    private String name;

    /**
     * Creează o regiune cu un id și un nume
     * @param id
     * @param name
     */
    public Region(int id,String name)
    {
        this.id=id;
        this.name=name;
    }
    public Region(String name)
    {
        this.name=name;
    }
    public Region(int id)
    {
        this.id=id;
    }
    public int getRegionId(){
        return id;
    }
    public String getRegion(){
        return name;
    }
    public boolean equals(Region region)
    {
        return this.name.equals(region.name);
    }
    @Override
    public String toString(){
        return "REGIUNEA : " + id + " " + name;
    }
}
