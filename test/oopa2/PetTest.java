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
 * @author 50050809
 */
public class PetTest {

    public PetTest() {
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
     * Test 1 of 2 getPetID method, of class Pet.
     */
    @Test
    public void testGetPetID() {
        System.out.println("getPetID");
        Pet instance = new Dog(102, "Bob", "07522746360", "111 My Ladys Road", "13 Years: 1 Months", "Dog", true, "Dry", true, "Poodle");
        int expResult = 102;
        int result = instance.getPetID();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 2 of 2 getPetID method, of class Pet.
     */
    @Test
    public void testGetPetID2() {
        System.out.println("getPetID");
        Pet instance = new Cat(103, "Martin", "02890256000", "Millfield", "2 Years: 0 Months", "Cat", true, true, false, true);
        int expResult = 103;
        int result = instance.getPetID();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 1 of 2 setPetID method, of class Pet.
     */
    @Test
    public void testSetPetID() {
        System.out.println("setPetID");
        int petID = 245;
        Pet instance = new Dog(102, "Bob", "07522746360", "111 My Ladys Road", "13 Years: 1 Months", "Dog", true, "Dry", true, "Poodle");
        instance.setPetID(petID);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 2 of 2 setPetID method, of class Pet.
     */
    @Test
    public void testSetPetID2() {
        System.out.println("setPetID");
        int petID = 105;
        Pet instance = new Cat(103, "Martin", "02890256000", "Millfield", "2 Years: 0 Months", "Cat", true, true, false, true);
        instance.setPetID(petID);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 1 of 2 getOwnerName method, of class Pet.
     */
    @Test
    public void testGetOwnerName() {
        System.out.println("getOwnerName");
        Pet instance = new Dog(102, "Bob", "07522746360", "111 My Ladys Road", "13 Years: 1 Months", "Dog", true, "Dry", true, "Poodle");
        String expResult = "Bob";
        String result = instance.getOwnerName();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 2 of 2 getOwnerName method, of class Pet.
     */
    @Test
    public void testGetOwnerName2() {
        System.out.println("getOwnerName");
        Pet instance = new Cat(103, "Martin", "02890256000", "Millfield", "2 Years: 0 Months", "Cat", true, true, false, true);
        String expResult = "Martin";
        String result = instance.getOwnerName();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 1 of 2 setOwnerName method, of class Pet.
     */
    @Test
    public void testSetOwnerName() {
        System.out.println("setOwnerName");
        String ownerName = "Martin";
        Pet instance = new Dog(102, "Bob", "07522746360", "111 My Ladys Road", "13 Years: 1 Months", "Dog", true, "Dry", true, "Poodle");
        instance.setOwnerName(ownerName);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 2 of 2 setOwnerName method, of class Pet.
     */
    @Test
    public void testSetOwnerName2() {
        System.out.println("setOwnerName");
        String ownerName = "Bob";
        Pet instance = new Cat(103, "Martin", "02890256000", "Millfield", "2 Years: 0 Months", "Cat", true, true, false, true);
        instance.setOwnerName(ownerName);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 1 of 2 getTelephone method, of class Pet.
     */
    @Test
    public void testGetTelephone() {
        System.out.println("getTelephone");
        Pet instance = new Dog(102, "Bob", "07522746360", "111 My Ladys Road", "13 Years: 1 Months", "Dog", true, "Dry", true, "Poodle");
        String expResult = "07522746360";
        String result = instance.getTelephone();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 2 of 2 getTelephone method, of class Pet.
     */
    @Test
    public void testGetTelephone2() {
        System.out.println("getTelephone");
        Pet instance = new Cat(103, "Martin", "02890256000", "Millfield", "2 Years: 0 Months", "Cat", true, true, false, true);
        String expResult = "02890256000";
        String result = instance.getTelephone();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 1 of 2 setTelephone method, of class Pet.
     */
    @Test
    public void testSetTelephone() {
        System.out.println("setTelephone");
        String telephone = "02890265000";
        Pet instance = new Dog(102, "Bob", "07522746360", "111 My Ladys Road", "13 Years: 1 Months", "Dog", true, "Dry", true, "Poodle");
        instance.setTelephone(telephone);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 2 of 2 setTelephone method, of class Pet.
     */
    @Test
    public void testSetTelephone2() {
        System.out.println("setTelephone");
        String telephone = "07522746360";
        Pet instance = new Cat(103, "Martin", "02890256000", "Millfield", "2 Years: 0 Months", "Cat", true, true, false, true);
        instance.setTelephone(telephone);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 1 of 2 getAddress method, of class Pet.
     */
    @Test
    public void testGetAddress() {
        System.out.println("getAddress");
        Pet instance = new Dog(102, "Bob", "07522746360", "111 My Ladys Road", "13 Years: 1 Months", "Dog", true, "Dry", true, "Poodle");
        String expResult = "111 My Ladys Road";
        String result = instance.getAddress();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 2 of 2 getAddress method, of class Pet.
     */
    @Test
    public void testGetAddress2() {
        System.out.println("getAddress");
        Pet instance = new Cat(103, "Martin", "02890256000", "Millfield", "2 Years: 0 Months", "Cat", true, true, false, true);
        String expResult = "Millfield";
        String result = instance.getAddress();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 1 of 2 setAddress method, of class Pet.
     */
    @Test
    public void testSetAddress() {
        System.out.println("setAddress");
        String address = "In A House";
        Pet instance = new Dog(102, "Bob", "07522746360", "111 My Ladys Road", "13 Years: 1 Months", "Dog", true, "Dry", true, "Poodle");
        instance.setAddress(address);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 2 of 2 setAddress method, of class Pet.
     */
    @Test
    public void testSetAddress2() {
        System.out.println("setAddress");
        String address = "Belfast";
        Pet instance = new Cat(103, "Martin", "02890256000", "Millfield", "2 Years: 0 Months", "Cat", true, true, false, true);
        instance.setAddress(address);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 1 of 2 getPetAge method, of class Pet.
     */
    @Test
    public void testGetPetAge() {
        System.out.println("getPetAge");
        Pet instance = new Dog(102, "Bob", "07522746360", "111 My Ladys Road", "13 Years: 1 Months", "Dog", true, "Dry", true, "Poodle");
        String expResult = "13 Years: 1 Months";
        String result = instance.getPetAge();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 2 of 2 getPetAge method, of class Pet.
     */
    @Test
    public void testGetPetAge2() {
        System.out.println("getPetAge");
        Pet instance = new Cat(103, "Martin", "02890256000", "Millfield", "2 Years: 0 Months", "Cat", true, true, false, true);
        String expResult = "2 Years: 0 Months";
        String result = instance.getPetAge();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 1 of 2 setPetAge method, of class Pet.
     */
    @Test
    public void testSetPetAge() {
        System.out.println("setPetAge");
        String petAge = "17 Years: 9 Months";
        Pet instance = new Dog(102, "Bob", "07522746360", "111 My Ladys Road", "13 Years: 1 Months", "Dog", true, "Dry", true, "Poodle");
        instance.setPetAge(petAge);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 2 of 2 setPetAge method, of class Pet.
     */
    @Test
    public void testSetPetAge2() {
        System.out.println("setPetAge");
        String petAge = "4 Years: 2 Months";
        Pet instance = new Cat(103, "Martin", "02890256000", "Millfield", "2 Years: 0 Months", "Cat", true, true, false, true);
        instance.setPetAge(petAge);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 1 of 2 getPetType method, of class Pet.
     */
    @Test
    public void testGetPetType() {
        System.out.println("getPetType");
        Pet instance = new Dog(102, "Bob", "07522746360", "111 My Ladys Road", "13 Years: 1 Months", "Dog", true, "Dry", true, "Poodle");
        String expResult = "Dog";
        String result = instance.getPetType();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 2 of 2 getPetType method, of class Pet.
     */
    @Test
    public void testGetPetType2() {
        System.out.println("getPetType");
        Pet instance = new Cat(103, "Martin", "02890256000", "Millfield", "2 Years: 0 Months", "Cat", true, true, false, true);
        String expResult = "Cat";
        String result = instance.getPetType();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 1 of 2 setPetType method, of class Pet.
     */
    @Test
    public void testSetPetType() {
        System.out.println("setPetType");
        String petType = "Cat";
        Pet instance = new Dog(102, "Bob", "07522746360", "111 My Ladys Road", "13 Years: 1 Months", "Dog", true, "Dry", true, "Poodle");
        instance.setPetType(petType);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 2 of 2 setPetType method, of class Pet.
     */
    @Test
    public void testSetPetType2() {
        System.out.println("setPetType");
        String petType = "Rabbit";
        Pet instance = new Cat(103, "Martin", "02890256000", "Millfield", "2 Years: 0 Months", "Cat", true, true, false, true);
        instance.setPetType(petType);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }
}
