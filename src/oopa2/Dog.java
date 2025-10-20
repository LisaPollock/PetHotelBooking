/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package oopa2;

/**
 *
 * @author 50050809
 */

public class Dog extends Pet {

    private boolean requiresWalking;
    private String feedType;
    private boolean grooming;
    private String breed;

    public Dog(int petID, String ownerName, String telephone, String address, String petAge, String petType, boolean requiresWalking, String feedType, boolean grooming, String breed) {
        super(petID, ownerName, telephone, address, petAge, petType);
        this.requiresWalking = requiresWalking;
        this.feedType = feedType;
        this.grooming = grooming;
        this.breed = breed;
    }

    public boolean isRequiresWalking() {
        return requiresWalking;
    }

    public void setRequiresWalking(boolean requiresWalking) {
        this.requiresWalking = requiresWalking;
    }

    public String isFeedType() {
        return feedType;
    }

    public void setFeedType(String feedType) {
        this.feedType = feedType;
    }

    public boolean isGrooming() {
        return grooming;
    }

    public void setGrooming(boolean grooming) {
        this.grooming = grooming;
    }

    public String getBreed() {
        return breed;
    }

    public void setBreed(String breed) {
        this.breed = breed;
    }

    @Override
    public String toString() {
        return "Dog{" + "requiresWalking=" + requiresWalking + ", feedType=" + feedType + ", grooming=" + grooming + ", breed=" + breed + '}';
    }
}
