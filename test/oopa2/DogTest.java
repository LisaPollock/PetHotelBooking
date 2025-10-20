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
 * @author bootl
 */
public class DogTest {

    public DogTest() {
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
     * Test 1 of 2 isRequiresWalking method, of class Dog.
     */
    @Test
    public void testIsRequiresWalking() {
        System.out.println("isRequiresWalking");
        Dog instance = new Dog(102, "Bob", "07522746360", "111 My Ladys Road", "13 Years: 1 Months", "Dog", true, "Dry", true, "Poodle");
        boolean expResult = true;
        boolean result = instance.isRequiresWalking();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 2 of 2 isRequiresWalking method, of class Dog.
     */
    @Test
    public void testIsRequiresWalking2() {
        System.out.println("isRequiresWalking");
        Dog instance = new Dog(105, "Martin", "02890256000", "Millfield", "23 Years: 10 Months", "Dog", true, "Dry", true, "Labrador");
        boolean expResult = true;
        boolean result = instance.isRequiresWalking();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 1 of 2 setRequiresWalking method, of class Dog.
     */
    @Test
    public void testSetRequiresWalking() {
        System.out.println("setRequiresWalking");
        boolean requiresWalking = false;
        Dog instance = new Dog(102, "Bob", "07522746360", "111 My Ladys Road", "13 Years: 1 Months", "Dog", true, "Dry", true, "Poodle");
        instance.setRequiresWalking(requiresWalking);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 2 of 2 setRequiresWalking method, of class Dog.
     */
    @Test
    public void testSetRequiresWalking2() {
        System.out.println("setRequiresWalking");
        boolean requiresWalking = false;
        Dog instance = new Dog(105, "Martin", "02890256000", "Millfield", "23 Years: 10 Months", "Dog", true, "Dry", true, "Labrador");
        instance.setRequiresWalking(requiresWalking);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 1 of 2 isFeedType method, of class Dog.
     */
    @Test
    public void testIsFeedType() {
        System.out.println("isFeedType");
        Dog instance = new Dog(102, "Bob", "07522746360", "111 My Ladys Road", "13 Years: 1 Months", "Dog", true, "Dry", true, "Poodle");
        String expResult = "Dry";
        String result = instance.isFeedType();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 2 of 2 isFeedType method, of class Dog.
     */
    @Test
    public void testIsFeedType2() {
        System.out.println("isFeedType");
        Dog instance = new Dog(105, "Martin", "02890256000", "Millfield", "23 Years: 10 Months", "Dog", true, "Dry", true, "Labrador");
        String expResult = "Dry";
        String result = instance.isFeedType();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 1 of 2 setFeedType method, of class Dog.
     */
    @Test
    public void testSetFeedType() {
        System.out.println("setFeedType");
        String feedType = "Wet";
        Dog instance = new Dog(102, "Bob", "07522746360", "111 My Ladys Road", "13 Years: 1 Months", "Dog", true, "Dry", true, "Poodle");
        instance.setFeedType(feedType);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 2 of 2 setFeedType method, of class Dog.
     */
    @Test
    public void testSetFeedType2() {
        System.out.println("setFeedType");
        String feedType = "Wet";
        Dog instance = new Dog(105, "Martin", "02890256000", "Millfield", "23 Years: 10 Months", "Dog", true, "Dry", true, "Labrador");
        instance.setFeedType(feedType);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 1 of 2 isGrooming method, of class Dog.
     */
    @Test
    public void testIsGrooming() {
        System.out.println("isGrooming");
        Dog instance = new Dog(102, "Bob", "07522746360", "111 My Ladys Road", "13 Years: 1 Months", "Dog", true, "Dry", true, "Poodle");
        boolean expResult = true;
        boolean result = instance.isGrooming();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 2of 2 isGrooming method, of class Dog.
     */
    @Test
    public void testIsGrooming2() {
        System.out.println("isGrooming");
        Dog instance = new Dog(105, "Martin", "02890256000", "Millfield", "23 Years: 10 Months", "Dog", true, "Dry", false, "Labrador");
        boolean expResult = false;
        boolean result = instance.isGrooming();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 1 of 2 setGrooming method, of class Dog.
     */
    @Test
    public void testSetGrooming() {
        System.out.println("setGrooming");
        boolean grooming = false;
        Dog instance = new Dog(102, "Bob", "07522746360", "111 My Ladys Road", "13 Years: 1 Months", "Dog", true, "Dry", true, "Poodle");
        instance.setGrooming(grooming);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 2 of 2 setGrooming method, of class Dog.
     */
    @Test
    public void testSetGrooming2() {
        System.out.println("setGrooming");
        boolean grooming = true;
        Dog instance = new Dog(105, "Martin", "02890256000", "Millfield", "23 Years: 10 Months", "Dog", true, "Dry", false, "Labrador");
        instance.setGrooming(grooming);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 1 of 2 getBreed method, of class Dog.
     */
    @Test
    public void testGetBreed() {
        System.out.println("getBreed");
        Dog instance = new Dog(102, "Bob", "07522746360", "111 My Ladys Road", "13 Years: 1 Months", "Dog", true, "Dry", true, "Poodle");
        String expResult = "Poodle";
        String result = instance.getBreed();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 2 of 2 getBreed method, of class Dog.
     */
    @Test
    public void testGetBreed2() {
        System.out.println("getBreed");
        Dog instance = new Dog(105, "Martin", "02890256000", "Millfield", "23 Years: 10 Months", "Dog", true, "Dry", true, "Labrador");
        String expResult = "Labrador";
        String result = instance.getBreed();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 1 of 2 setBreed method, of class Dog.
     */
    @Test
    public void testSetBreed() {
        System.out.println("setBreed");
        String breed = "Mongrel";
        Dog instance = new Dog(102, "Bob", "07522746360", "111 My Ladys Road", "13 Years: 1 Months", "Dog", true, "Dry", true, "Poodle");
        instance.setBreed(breed);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 2 of 2 setBreed method, of class Dog.
     */
    @Test
    public void testSetBreed2() {
        System.out.println("setBreed");
        String breed = "Dalmation";
        Dog instance = new Dog(105, "Martin", "02890256000", "Millfield", "23 Years: 10 Months", "Dog", true, "Dry", true, "Labrador");
        instance.setBreed(breed);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 1 of 2 toString method, of class Dog.
     */
    @Test
    public void testToString() {
        System.out.println("toString");
        Dog instance = new Dog(102, "Bob", "07522746360", "111 My Ladys Road", "13 Years: 1 Months", "Dog", true, "Dry", true, "Poodle");
        String expResult = "Dog{requiresWalking=true, feedType=Dry, grooming=true, breed=Poodle}";
        String result = instance.toString();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 2 of 2 toString method, of class Dog.
     */
    @Test
    public void testToString2() {
        System.out.println("toString");
        Dog instance = new Dog(105, "Martin", "02890256000", "Millfield", "23 Years: 10 Months", "Dog", true, "Dry", false, "Labrador");
        String expResult = "Dog{requiresWalking=true, feedType=Dry, grooming=false, breed=Labrador}";
        String result = instance.toString();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }
}
