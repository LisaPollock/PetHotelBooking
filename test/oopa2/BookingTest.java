/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package oopa2;

import java.time.LocalDate;
import java.time.LocalTime;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author 50050809
 */
public class BookingTest {

    public BookingTest() {
    }

    @BeforeClass
    public static void setUpClass() {
    }

    @AfterClass
    public static void tearDownClass() {
    }

    @Before
    public void setUp() {
    }

    @After
    public void tearDown() {
    }

    /**
     * Test 1 of 2 getBookingID method, of class Booking.
     */
    @Test
    public void testGetBookingID() {
        System.out.println("getBookingID");
        Booking instance = new Booking(101, 101, 101, LocalDate.of(2025, 07, 23), LocalTime.of(12, 00), "Lisa");
        int expResult = 101;
        int result = instance.getBookingID();
        assertEquals(expResult, result);
        System.out.println(expResult);
        System.out.println(result);
        //fail("The test case is a prototype.");
    }

    /**
     * Test 2 of 2 getBookingID method, of class Booking.
     */
    @Test
    public void testGetBookingID2() {
        System.out.println("getBookingID");
        Booking instance = new Booking(103, 103, 103, LocalDate.of(2025, 12, 24), LocalTime.of(13, 00), "Paddy");
        int expResult = 103;
        int result = instance.getBookingID();
        assertEquals(expResult, result);
        System.out.println(expResult);
        System.out.println(result);
        //fail("The test case is a prototype.");
    }

    /**
     * Test 1 of 2 setBookingID method, of class Booking.
     */
    @Test
    public void testSetBookingID() {
        System.out.println("setBookingID");
        int bookingID = 105;
        Booking instance = new Booking(101, 101, 101, LocalDate.of(2025, 07, 23), LocalTime.of(12, 00), "Lisa");
        instance.setBookingID(bookingID);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 2 of 2 setBookingID method, of class Booking.
     */
    @Test
    public void testSetBookingID2() {
        System.out.println("setBookingID");
        int bookingID = 106;
        Booking instance = new Booking(103, 103, 103, LocalDate.of(2025, 12, 24), LocalTime.of(13, 00), "Paddy");
        instance.setBookingID(bookingID);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 1 of 2 getCubicleID method, of class Booking.
     */
    @Test
    public void testGetCubicleID() {
        System.out.println("getCubicleID");
        Booking instance = new Booking(101, 101, 101, LocalDate.of(2025, 07, 23), LocalTime.of(12, 00), "Lisa");
        int expResult = 101;
        int result = instance.getCubicleID();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 2 of 2 getCubicleID method, of class Booking.
     */
    @Test
    public void testGetCubicleID2() {
        System.out.println("getCubicleID");
        Booking instance = new Booking(103, 103, 103, LocalDate.of(2025, 12, 24), LocalTime.of(13, 00), "Paddy");
        int expResult = 103;
        int result = instance.getCubicleID();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 1 of 2 setCubicleID method, of class Booking.
     */
    @Test
    public void testSetCubicleID() {
        System.out.println("setCubicleID");
        int cubicleID = 108;
        Booking instance = new Booking(101, 101, 101, LocalDate.of(2025, 07, 23), LocalTime.of(12, 00), "Lisa");
        instance.setCubicleID(cubicleID);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 2 of 2 setCubicleID method, of class Booking.
     */
    @Test
    public void testSetCubicleID2() {
        System.out.println("setCubicleID");
        int cubicleID = 176;
        Booking instance = new Booking(103, 103, 103, LocalDate.of(2025, 12, 24), LocalTime.of(13, 00), "Paddy");
        instance.setCubicleID(cubicleID);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 1 of 2 getPetID method, of class Booking.
     */
    @Test
    public void testGetPetID() {
        System.out.println("getPetID");
        Booking instance = new Booking(101, 101, 101, LocalDate.of(2025, 07, 23), LocalTime.of(12, 00), "Lisa");
        int expResult = 101;
        int result = instance.getPetID();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 2 of 2 getPetID method, of class Booking.
     */
    @Test
    public void testGetPetID2() {
        System.out.println("getPetID");
        Booking instance = new Booking(103, 103, 103, LocalDate.of(2025, 12, 24), LocalTime.of(13, 00), "Paddy");
        int expResult = 103;
        int result = instance.getPetID();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 1 of 2 setPetID method, of class Booking.
     */
    @Test
    public void testSetPetID() {
        System.out.println("setPetID");
        int petID = 165;
        Booking instance = new Booking(101, 101, 101, LocalDate.of(2025, 07, 23), LocalTime.of(12, 00), "Lisa");
        instance.setPetID(petID);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 1 of 2 setPetID method, of class Booking.
     */
    @Test
    public void testSetPetID2() {
        System.out.println("setPetID");
        int petID = 135;
        Booking instance = new Booking(103, 103, 103, LocalDate.of(2025, 12, 24), LocalTime.of(13, 00), "Paddy");
        instance.setPetID(petID);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 1 of 2 getDate method, of class Booking.
     */
    @Test
    public void testGetDate() {
        System.out.println("getDate");
        Booking instance = new Booking(101, 101, 101, LocalDate.of(2025, 07, 23), LocalTime.of(12, 00), "Lisa");
        LocalDate expResult = LocalDate.of(2025, 07, 23);
        LocalDate result = instance.getDate();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 2 of 2 getDate method, of class Booking.
     */
    @Test
    public void testGetDate2() {
        System.out.println("getDate");
        Booking instance = new Booking(103, 103, 103, LocalDate.of(2025, 12, 24), LocalTime.of(13, 00), "Paddy");
        LocalDate expResult = LocalDate.of(2025, 12, 24);
        LocalDate result = instance.getDate();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 1 of 2 setDate method, of class Booking.
     */
    @Test
    public void testSetDate() {
        System.out.println("setDate");
        LocalDate date = LocalDate.of(2026, 04, 23);
        Booking instance = new Booking(101, 101, 101, LocalDate.of(2025, 07, 23), LocalTime.of(12, 00), "Lisa");
        instance.setDate(date);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 2 of 2 setDate method, of class Booking.
     */
    @Test
    public void testSetDate2() {
        System.out.println("setDate");
        LocalDate date = LocalDate.of(2026, 11, 23);
        Booking instance = new Booking(103, 103, 103, LocalDate.of(2025, 12, 24), LocalTime.of(13, 00), "Paddy");
        instance.setDate(date);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 1 of 2 getTime method, of class Booking.
     */
    @Test
    public void testGetTime() {
        System.out.println("getTime");
        Booking instance = new Booking(101, 101, 101, LocalDate.of(2025, 07, 23), LocalTime.of(12, 00), "Lisa");
        LocalTime expResult = LocalTime.of(12, 0);
        LocalTime result = instance.getTime();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 2 of 2 getTime method, of class Booking.
     */
    @Test
    public void testGetTime2() {
        System.out.println("getTime");
        Booking instance = new Booking(103, 103, 103, LocalDate.of(2025, 12, 24), LocalTime.of(13, 00), "Paddy");
        LocalTime expResult = LocalTime.of(13, 00);
        LocalTime result = instance.getTime();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 1 of 2 setTime method, of class Booking.
     */
    @Test
    public void testSetTime() {
        System.out.println("setTime");
        LocalTime time = LocalTime.of(23, 00);
        Booking instance = new Booking(101, 101, 101, LocalDate.of(2025, 07, 23), LocalTime.of(12, 00), "Lisa");
        instance.setTime(time);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 2 of 2 setTime method, of class Booking.
     */
    @Test
    public void testSetTime2() {
        System.out.println("setTime");
        LocalTime time = LocalTime.of(17, 00);
        Booking instance = new Booking(103, 103, 103, LocalDate.of(2025, 12, 24), LocalTime.of(13, 00), "Paddy");
        instance.setTime(time);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 1 of 2 getBookedBy method, of class Booking.
     */
    @Test
    public void testGetBookedBy() {
        System.out.println("getBookedBy");
        Booking instance = new Booking(101, 101, 101, LocalDate.of(2025, 07, 23), LocalTime.of(12, 00), "Lisa");
        String expResult = "Lisa";
        String result = instance.getBookedBy();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 2 of 2 getBookedBy method, of class Booking.
     */
    @Test
    public void testGetBookedBy2() {
        System.out.println("getBookedBy");
        Booking instance = new Booking(103, 103, 103, LocalDate.of(2025, 12, 24), LocalTime.of(13, 00), "Paddy");
        String expResult = "Paddy";
        String result = instance.getBookedBy();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 1 of 2 setBookedBy method, of class Booking.
     */
    @Test
    public void testSetBookedBy() {
        System.out.println("setBookedBy");
        String bookedBy = "John";
        Booking instance = new Booking(101, 101, 101, LocalDate.of(2025, 07, 23), LocalTime.of(12, 00), "Lisa");
        instance.setBookedBy(bookedBy);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 2 of 2 setBookedBy method, of class Booking.
     */
    @Test
    public void testSetBookedBy2() {
        System.out.println("setBookedBy");
        String bookedBy = "Martin";
        Booking instance = new Booking(103, 103, 103, LocalDate.of(2025, 12, 24), LocalTime.of(13, 00), "Paddy");
        instance.setBookedBy(bookedBy);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 1 of 2 toString method, of class Booking.
     */
    @Test
    public void testToString() {
        System.out.println("toString");
        Booking instance = new Booking(101, 101, 101, LocalDate.of(2025, 07, 23), LocalTime.of(12, 00), "Lisa");
        String expResult = "Booking{bookingID=101, cubicleID=101, petID=101, date=2025-07-23, time=12:00, bookedBy=Lisa}";
        String result = instance.toString();
        System.out.println("Actual toString(): " + result);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 2 of 2 toString method, of class Booking.
     */
    @Test
    public void testToString2() {
        System.out.println("toString");
        Booking instance = new Booking(103, 103, 103, LocalDate.of(2025, 12, 24), LocalTime.of(13, 00), "Paddy");
        String expResult = "Booking{bookingID=103, cubicleID=103, petID=103, date=2025-12-24, time=13:00, bookedBy=Paddy}";
        String result = instance.toString();
        System.out.println("Actual toString(): " + result);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }
}
