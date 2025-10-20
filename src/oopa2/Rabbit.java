/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package oopa2;

/**
 *
 * @author 50050809
 */
public class Rabbit extends Pet {

    private boolean carrots;
    private boolean lettuce;

    public Rabbit(int petID, String ownerName, String telephone, String address, String petAge, String petType, boolean carrots, boolean lettuce) {
        super(petID, ownerName, telephone, address, petAge, petType);
        this.carrots = carrots;
        this.lettuce = lettuce;
    }

    public boolean isCarrots() {
        return carrots;
    }

    public void setCarrots(boolean carrots) {
        this.carrots = carrots;
    }

    public boolean isLettuce() {
        return lettuce;
    }

    public void setLettuce(boolean lettuce) {
        this.lettuce = lettuce;
    }

    @Override
    public String toString() {
        return "Rabbit{" + "carrots=" + carrots + ", lettuce=" + lettuce + '}';
    }
}
