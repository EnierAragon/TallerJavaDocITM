/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cr.ac.ucr.tallerjavadoc.Model;

/**
 *
 * @author enier
 */
public class UserData {

    private String id;
    private int cash;
    private boolean death;
    private String name;
    private double Karma;

    public UserData() {
    }

    public UserData(String id, int cash, boolean death, String name) {
        this.id = id;
        this.cash = cash;
        this.death = death;
        this.name = name;
        karmaCalc();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public int getCash() {
        return cash;
    }

    public void setCash(int cash) {
        this.cash = cash;
    }

    public boolean isDeath() {
        return death;
    }

    public void setDeath(boolean death) {
        this.death = death;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getKarma() {
        return Karma;
    }

    public void setKarma(double Karma) {
        this.Karma = Karma;
    }

    public void deleteData() {
        this.id = "";
        this.name = "";
        this.cash = 0;
        this.death = false;

    }

    public void karmaCalc() {
        Karma = (((Math.random() + 0.2) * 800) / (Math.random() + 0.2) * 3);
    }

}
