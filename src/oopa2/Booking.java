/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package oopa2;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 *
 * @author 50050809
 */
public class Booking {
    
    // Initialising variables for Bookings
    private int bookingID;
    private int cubicleID;
    private int petID;
    private LocalDate date;
    private LocalTime time;
    private String bookedBy;

    // Constructor for Bookings
    public Booking(int bookingID, int cubicleID, int petID, LocalDate date, LocalTime time, String bookedBy) {
        this.bookingID = bookingID;
        this.cubicleID = cubicleID;
        this.petID = petID;
        this.date = date;
        this.time = time;
        this.bookedBy = bookedBy;
    }

    // Getters and Setters for Bookings
    public int getBookingID() {
        return bookingID;
    }

    public void setBookingID(int bookingID) {
        this.bookingID = bookingID;
    }

    public int getCubicleID() {
        return cubicleID;
    }

    public void setCubicleID(int cubicleID) {
        this.cubicleID = cubicleID;
    }

    public int getPetID() {
        return petID;
    }

    public void setPetID(int petID) {
        this.petID = petID;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public LocalTime getTime() {
        return time;
    }

    public void setTime(LocalTime time) {
        this.time = time;
    }

    public String getBookedBy() {
        return bookedBy;
    }

    public void setBookedBy(String bookedBy) {
        this.bookedBy = bookedBy;
    }

    // ToString Constructor for displaying details.
    @Override
    public String toString() {
        return "Booking{" + "bookingID=" + bookingID + ", cubicleID=" + cubicleID + ", petID=" + petID + ", date=" + date + ", time=" + time + ", bookedBy=" + bookedBy + '}';
    }
}
