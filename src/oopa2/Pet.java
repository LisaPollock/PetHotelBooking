/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package oopa2;

/**
 *
 * @author 50050809
 */
public class Pet {

    private int petID;
    private String ownerName;
    private String telephone;
    private String address;
    private String petAge;
    private String petType;

    public Pet(int petID, String ownerName, String telephone, String address, String petAge, String petType) {
        this.petID = petID;
        this.ownerName = ownerName;
        this.telephone = telephone;
        this.address = address;
        this.petAge = petAge;
        this.petType = petType;
    }

    public int getPetID() {
        return petID;
    }

    public void setPetID(int petID) {
        this.petID = petID;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPetAge() {
        return petAge;
    }

    public void setPetAge(String petAge) {
        this.petAge = petAge;
    }

    public String getPetType() {
        return petType;
    }

    public void setPetType(String petType) {
        this.petType = petType;
    }
    
}
