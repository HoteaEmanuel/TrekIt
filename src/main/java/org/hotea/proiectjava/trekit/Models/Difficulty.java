package org.hotea.proiectjava.trekit.Models;

/**
 * Entitate
 * Reprezintă un nivel de dificultate a unei drumetii sau traseu
 * Contine informații: id, nume dificultății
 */
public class Difficulty {
    private int id;
    private String name;

    /**
     * Creează o dificultate cu id și nume
     * @param id
     * @param name
     */
    public Difficulty(int id,String name)
    {
        this.id=id;
        this.name=name;
    }
    public Difficulty(String name)
    {
        this.name=name;
    }
    public Difficulty(int id)
    {
        this.id=id;
    }
    public String getDifficultyLevel(){
        return name;
    }
    public int getId(){
        return id;
    }
    public void setDiffcultyLevel(String diffcultyLevel){
        this.name=diffcultyLevel;
    }
    public boolean equals(Difficulty difficulty)
    {
        return this.name.equals(difficulty.name);
    }
    @Override
    public String toString(){
        return "DIFICULTATE: " + name;
    }

}
