/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package oopa2;

import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author  50050809
 */
public class CubicleTest {

    public CubicleTest() {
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
     * Test 1 of 2 getCubicleID method, of class Cubicle.
     */
    @Test
    public void testGetCubicleID() {
        System.out.println("getCubicleID");
        Cubicle instance = new Cubicle(101, "Ground", 5, "Small", true);
        int expResult = 101;
        int result = instance.getCubicleID();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 2 of 2 getCubicleID method, of class Cubicle.
     */
    @Test
    public void testGetCubicleID2() {
        System.out.println("getCubicleID");
        Cubicle instance = new Cubicle(103, "Second", 22, "Large", true);
        int expResult = 103;
        int result = instance.getCubicleID();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 1 of 2 setCubicleID method, of class Cubicle.
     */
    @Test
    public void testSetCubicleID() {
        System.out.println("setCubicleID");
        int cubicleID = 104;
        Cubicle instance = new Cubicle(101, "Ground", 5, "Small", true);
        instance.setCubicleID(cubicleID);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 2 of 2 setCubicleID method, of class Cubicle.
     */
    @Test
    public void testSetCubicleID2() {
        System.out.println("setCubicleID");
        int cubicleID = 101;
        Cubicle instance = new Cubicle(103, "Second", 22, "Large", true);
        instance.setCubicleID(cubicleID);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 1 of 2 getFloor method, of class Cubicle.
     */
    @Test
    public void testGetFloor() {
        System.out.println("getFloor");
        Cubicle instance = new Cubicle(101, "Ground", 5, "Small", true);
        String expResult = "Ground";
        String result = instance.getFloor();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 2 of 2 getFloor method, of class Cubicle.
     */
    @Test
    public void testGetFloor2() {
        System.out.println("getFloor");
        Cubicle instance = new Cubicle(103, "Second", 22, "Large", true);
        String expResult = "Second";
        String result = instance.getFloor();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 1 of 2 setFloor method, of class Cubicle.
     */
    @Test
    public void testSetFloor() {
        System.out.println("setFloor");
        String floor = "Second";
        Cubicle instance = new Cubicle(101, "Ground", 5, "Small", true);
        instance.setFloor(floor);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 2 of 2 setFloor method, of class Cubicle.
     */
    @Test
    public void testSetFloor2() {
        System.out.println("setFloor");
        String floor = "Ground";
        Cubicle instance = new Cubicle(103, "Second", 22, "Large", true);
        instance.setFloor(floor);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 1 of 2 getCost method, of class Cubicle.
     */
    @Test
    public void testGetCost() {
        System.out.println("getCost");
        Cubicle instance = new Cubicle(101, "Ground", 5, "Small", true);
        double expResult = 5;
        double result = instance.getCost();
        assertEquals(expResult, result, 0);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 2 of 2 getCost method, of class Cubicle.
     */
    @Test
    public void testGetCost2() {
        System.out.println("getCost");
        Cubicle instance = new Cubicle(103, "Second", 22, "Large", true);
        double expResult = 22;
        double result = instance.getCost();
        assertEquals(expResult, result, 0);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 1 of 2 setCost method, of class Cubicle.
     */
    @Test
    public void testSetCost() {
        System.out.println("setCost");
        double cost = 2.5;
        Cubicle instance = new Cubicle(101, "Ground", 5, "Small", true);
        instance.setCost(cost);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 2 of 2 setCost method, of class Cubicle.
     */
    @Test
    public void testSetCost2() {
        System.out.println("setCost");
        double cost = 23.2;
        Cubicle instance = new Cubicle(103, "Second", 22, "Large", true);
        instance.setCost(cost);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 1 of 2 getSize method, of class Cubicle.
     */
    @Test
    public void testGetSize() {
        System.out.println("getSize");
        Cubicle instance = new Cubicle(101, "Ground", 5, "Small", true);
        String expResult = "Small";
        String result = instance.getSize();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 2 of 2 getSize method, of class Cubicle.
     */
    @Test
    public void testGetSize2() {
        System.out.println("getSize");
        Cubicle instance = new Cubicle(103, "Second", 22, "Large", true);
        String expResult = "Large";
        String result = instance.getSize();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 1 of 2 setSize method, of class Cubicle.
     */
    @Test
    public void testSetSize() {
        System.out.println("setSize");
        String size = "Large";
        Cubicle instance = new Cubicle(101, "Ground", 5, "Small", true);
        instance.setSize(size);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 2 of 2 setSize method, of class Cubicle.
     */
    @Test
    public void testSetSize2() {
        System.out.println("setSize");
        String size = "Small";
        Cubicle instance = new Cubicle(103, "Second", 22, "Large", true);
        instance.setSize(size);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 1 of 2 isOccupied method, of class Cubicle.
     */
    @Test
    public void testIsOccupied() {
        System.out.println("isOccupied");
        Cubicle instance = new Cubicle(101, "Ground", 5, "Small", true);
        boolean expResult = true;
        boolean result = instance.isOccupied();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 2 of 2 isOccupied method, of class Cubicle.
     */
    @Test
    public void testIsOccupied2() {
        System.out.println("isOccupied");
        Cubicle instance = new Cubicle(103, "Second", 22, "Large", false);
        boolean expResult = false;
        boolean result = instance.isOccupied();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 1 of 2 setOccupied method, of class Cubicle.
     */
    @Test
    public void testSetOccupied() {
        System.out.println("setOccupied");
        boolean occupied = false;
        Cubicle instance = new Cubicle(101, "Ground", 5, "Small", true);
        instance.setOccupied(occupied);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 2 of 2 setOccupied method, of class Cubicle.
     */
    @Test
    public void testSetOccupied2() {
        System.out.println("setOccupied");
        boolean occupied = true;
        Cubicle instance = new Cubicle(103, "Second", 22, "Large", false);
        instance.setOccupied(occupied);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 1 of 2 toString method, of class Cubicle.
     */
    @Test
    public void testToString() {
        System.out.println("toString");
        Cubicle instance = new Cubicle(101, "Ground", 5.0, "Small", true);
        String expResult = "Cubicle{cubicleID=101, floor=Ground, cost=5.0, size=Small, occupied=true}";
        String result = instance.toString();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 2 of 2 toString method, of class Cubicle.
     */
    @Test
    public void testToString2() {
        System.out.println("toString");
        Cubicle instance = new Cubicle(103, "Second", 22.0, "Large", true);
        String expResult = "Cubicle{cubicleID=103, floor=Second, cost=22.0, size=Large, occupied=true}";
        String result = instance.toString();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }
}
