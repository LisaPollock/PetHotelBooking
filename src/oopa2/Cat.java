/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package oopa2;

/**
 *
 * @author 50050809
 */
public class Cat extends Pet {

    private boolean foodTypeLamb;
    private boolean foodTypeChicken;
    private boolean foodTypeFish;
    private boolean toys;

    public Cat(int petID, String ownerName, String telephone, String address, String petAge, String petType, boolean foodTypeLamb, boolean foodTypeChicken, boolean foodTypeFish, boolean toys) {
        super(petID, ownerName, telephone, address, petAge, petType);
        this.foodTypeLamb = foodTypeLamb;
        this.foodTypeChicken = foodTypeChicken;
        this.foodTypeFish = foodTypeFish;
        this.toys = toys;
    }

    public boolean isFoodTypeLamb() {
        return foodTypeLamb;
    }

    public void setFoodTypeLamb(boolean foodTypeLamb) {
        this.foodTypeLamb = foodTypeLamb;
    }

    public boolean isFoodTypeChicken() {
        return foodTypeChicken;
    }

    public void setFoodTypeChicken(boolean foodTypeChicken) {
        this.foodTypeChicken = foodTypeChicken;
    }

    public boolean isFoodTypeFish() {
        return foodTypeFish;
    }

    public void setFoodTypeFish(boolean foodTypeFish) {
        this.foodTypeFish = foodTypeFish;
    }

    public boolean isToys() {
        return toys;
    }

    public void setToys(boolean toys) {
        this.toys = toys;
    }

    @Override
    public String toString() {
        return "Pet{" + "petID=" + this.getPetID() + ", ownerName=" + this.getOwnerName() + ", telephone=" + this.getTelephone() + ", address=" + this.getAddress() + ", petAge=" + this.getPetAge() + ", petType=" + this.getPetType() + ", foodTypeLamb=" + this.foodTypeLamb + ", foodTypeChicken=" + this.foodTypeChicken + ", foodTypeFish=" + this.foodTypeFish + ", toys=" + this.toys;
    }
    
    
}
