/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package oopa2;

import java.util.ArrayList;

/**
 *
 * @author 50050809
 */
public class AppData {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

    }
    //Array lists for pets, cubicles and bookings
    public static ArrayList<Pet> pets = new ArrayList<>();
    public static ArrayList<Cubicle> cubicles = new ArrayList<>();
    public static ArrayList<Booking> bookings = new ArrayList<>();
    
    // Initialisers for Jframes
    public static scrSplash scrSplash = new scrSplash();
    public static frmMenu frMenu = new frmMenu();
    public static frmBooking frBooking = new frmBooking();
    public static frmPet frPet = new frmPet();
    public static frmCubicle frCubicle = new frmCubicle();
    public static frmAddAPet frAddAPet = new frmAddAPet();
    public static frmAddACubicle frAddACubicle = new frmAddACubicle();
    public static frmAddABooking frAddABooking = new frmAddABooking();
    public static frmAvailableCubicles frAvailableCubicles = new frmAvailableCubicles();
    public static frmDeleteABooking frDeleteABooking = new frmDeleteABooking();
    public static frmViewABooking frViewABooking = new frmViewABooking();
    public static frmViewAllPets frViewAllPets = new frmViewAllPets();
    public static frmViewAllCubicles frViewAllCubicles = new frmViewAllCubicles();
    public static frmViewAllBookings frViewAllBookings = new frmViewAllBookings();
    public static frmViewSpecificPet frViewSpecificPet = new frmViewSpecificPet();
    public static frmAccessibility frAccessibility = new frmAccessibility();

    // Register for theme management
    static {
        ThemeManager.register(frMenu);
        ThemeManager.register(frBooking);
        ThemeManager.register(frPet);
        ThemeManager.register(frCubicle);
        ThemeManager.register(frAddAPet);
        ThemeManager.register(frAddACubicle);
        ThemeManager.register(frAddABooking);
        ThemeManager.register(frAvailableCubicles);
        ThemeManager.register(frDeleteABooking);
        ThemeManager.register(frViewABooking);
        ThemeManager.register(frViewAllPets);
        ThemeManager.register(frViewAllCubicles);
        ThemeManager.register(frViewSpecificPet);
        ThemeManager.register(frAccessibility);
        ThemeManager.register(frViewAllBookings);
    }
}
