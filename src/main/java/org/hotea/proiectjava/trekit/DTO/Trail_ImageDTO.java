package org.hotea.proiectjava.trekit.DTO;

public class Trail_ImageDTO {
    private String imagePath;
    private int trail_id;
    public Trail_ImageDTO(int trail_id,String imagePath)
    {
        this.trail_id=trail_id;
        this.imagePath=imagePath;
    }
    public String getImagePath(){
        return imagePath;
    }
    public int getTrailId(){
        return trail_id;
    }
    @Override
    public String toString(){
        return "TRAIL IMAGE:" + trail_id + " "  + imagePath;
    }
}
