/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package oopa2;

/**
 *
 * @author 50050809
 */
public class Cubicle {
   
    private int cubicleID;
    private String floor;
    private double cost;
    private String size;
    private boolean occupied;

    public Cubicle(int cubicleID, String floor, double cost, String size, boolean occupied) {
        this.cubicleID = cubicleID;
        this.floor = floor;
        this.cost = cost;
        this.size = size;
        this.occupied = occupied;
    }

    public int getCubicleID() {
        return cubicleID;
    }

    public void setCubicleID(int cubicleID) {
        this.cubicleID = cubicleID;
    }

    public String getFloor() {
        return floor;
    }

    public void setFloor(String floor) {
        this.floor = floor;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public boolean isOccupied() {
        return occupied;
    }

    public void setOccupied(boolean occupied) {
        this.occupied = occupied;
    }

    @Override
    public String toString() {
        return "Cubicle{" + "cubicleID=" + cubicleID + ", floor=" + floor + ", cost=" + cost + ", size=" + size + ", occupied=" + occupied + '}';
    }
}
