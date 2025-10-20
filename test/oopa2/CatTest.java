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
public class CatTest {

    public CatTest() {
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
     * Test 1 of 2 isFoodTypeLamb method, of class Cat.
     */
    @Test
    public void testIsFoodTypeLamb() {
        System.out.println("isFoodTypeLamb");
        Cat instance = new Cat(104, "Martin", "02890256000", "Millfield", "23 Years: 10 Months", "Cat", true, true, false, true);
        boolean expResult = true;
        boolean result = instance.isFoodTypeLamb();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 2 of 2 isFoodTypeLamb method, of class Cat.
     */
    @Test
    public void testIsFoodTypeLamb2() {
        System.out.println("isFoodTypeLamb");
        Cat instance = new Cat(105, "Bob", "07522746360", "111 My Ladys Road", "29 Years: 11 Months", "Cat", false, true, false, true);
        boolean expResult = false;
        boolean result = instance.isFoodTypeLamb();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 1 of 2 setFoodTypeLamb method, of class Cat.
     */
    @Test
    public void testSetFoodTypeLamb() {
        System.out.println("setFoodTypeLamb");
        boolean foodTypeLamb = true;
        Cat instance = new Cat(104, "Martin", "02890256000", "Millfield", "23 Years: 10 Months", "Cat", false, true, false, true);
        instance.setFoodTypeLamb(foodTypeLamb);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 2 of 2 setFoodTypeLamb method, of class Cat.
     */
    @Test
    public void testSetFoodTypeLamb2() {
        System.out.println("setFoodTypeLamb");
        boolean foodTypeLamb = false;
        Cat instance = new Cat(105, "Bob", "07522746360", "111 My Ladys Road", "29 Years: 11 Months", "Cat", true, true, false, true);
        instance.setFoodTypeLamb(foodTypeLamb);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 1 of 2 isFoodTypeChicken method, of class Cat.
     */
    @Test
    public void testIsFoodTypeChicken() {
        System.out.println("isFoodTypeChicken");
        Cat instance = new Cat(104, "Martin", "02890256000", "Millfield", "23 Years: 10 Months", "Cat", true, true, false, true);
        boolean expResult = true;
        boolean result = instance.isFoodTypeChicken();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 2 of 2 isFoodTypeChicken method, of class Cat.
     */
    @Test
    public void testIsFoodTypeChicken2() {
        System.out.println("isFoodTypeChicken");
        Cat instance = new Cat(105, "Bob", "07522746360", "111 My Ladys Road", "29 Years: 11 Months", "Cat", true, false, false, true);
        boolean expResult = false;
        boolean result = instance.isFoodTypeChicken();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 1 of 2 setFoodTypeChicken method, of class Cat.
     */
    @Test
    public void testSetFoodTypeChicken() {
        System.out.println("setFoodTypeChicken");
        boolean foodTypeChicken = false;
        Cat instance = new Cat(104, "Martin", "02890256000", "Millfield", "23 Years: 10 Months", "Cat", true, true, false, true);
        instance.setFoodTypeChicken(foodTypeChicken);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 2 of 2 setFoodTypeChicken method, of class Cat.
     */
    @Test
    public void testSetFoodTypeChicken2() {
        System.out.println("setFoodTypeChicken");
        boolean foodTypeChicken = true;
        Cat instance = new Cat(105, "Bob", "07522746360", "111 My Ladys Road", "29 Years: 11 Months", "Cat", true, false, false, true);
        instance.setFoodTypeChicken(foodTypeChicken);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 1 of 2 isFoodTypeFish method, of class Cat.
     */
    @Test
    public void testIsFoodTypeFish() {
        System.out.println("isFoodTypeFish");
        Cat instance = new Cat(104, "Martin", "02890256000", "Millfield", "23 Years: 10 Months", "Cat", true, true, false, true);
        boolean expResult = false;
        boolean result = instance.isFoodTypeFish();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 2 of 2 isFoodTypeFish method, of class Cat.
     */
    @Test
    public void testIsFoodTypeFish2() {
        System.out.println("isFoodTypeFish");
        Cat instance = new Cat(105, "Bob", "07522746360", "111 My Ladys Road", "29 Years: 11 Months", "Cat", true, true, true, true);
        boolean expResult = true;
        boolean result = instance.isFoodTypeFish();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 1 of 2 setFoodTypeFish method, of class Cat.
     */
    @Test
    public void testSetFoodTypeFish() {
        System.out.println("setFoodTypeFish");
        boolean foodTypeFish = true;
        Cat instance = new Cat(104, "Martin", "02890256000", "Millfield", "23 Years: 10 Months", "Cat", true, true, false, true);
        instance.setFoodTypeFish(foodTypeFish);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 2 of 2 setFoodTypeFish method, of class Cat.
     */
    @Test
    public void testSetFoodTypeFish2() {
        System.out.println("setFoodTypeFish");
        boolean foodTypeFish = false;
        Cat instance = new Cat(105, "Bob", "07522746360", "111 My Ladys Road", "29 Years: 11 Months", "Cat", true, true, true, true);
        instance.setFoodTypeFish(foodTypeFish);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 1 of 2 isToys method, of class Cat.
     */
    @Test
    public void testIsToys() {
        System.out.println("isToys");
        Cat instance = new Cat(104, "Martin", "02890256000", "Millfield", "23 Years: 10 Months", "Cat", true, true, false, true);
        boolean expResult = true;
        boolean result = instance.isToys();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 2 of 2 isToys method, of class Cat.
     */
    @Test
    public void testIsToys2() {
        System.out.println("isToys");
        Cat instance = new Cat(105, "Bob", "07522746360", "111 My Ladys Road", "29 Years: 11 Months", "Cat", true, true, false, false);
        boolean expResult = false;
        boolean result = instance.isToys();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 1 of 2 setToys method, of class Cat.
     */
    @Test
    public void testSetToys() {
        System.out.println("setToys");
        boolean toys = false;
        Cat instance = new Cat(104, "Martin", "02890256000", "Millfield", "23 Years: 10 Months", "Cat", true, true, false, true);
        instance.setToys(toys);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 2 of 2 setToys method, of class Cat.
     */
    @Test
    public void testSetToys2() {
        System.out.println("setToys");
        boolean toys = true;
        Cat instance = new Cat(105, "Bob", "07522746360", "111 My Ladys Road", "29 Years: 11 Months", "Cat", true, true, false, false);
        instance.setToys(toys);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 1 of 2 toString method, of class Cat.
     */
    @Test
    public void testToString() {
        System.out.println("toString");
        Cat instance = new Cat(104, "Martin", "02890256000", "Millfield", "23 Years: 10 Months", "Cat", true, true, false, true);
        String expResult = "Pet{petID=104, ownerName=Martin, telephone=02890256000, address=Millfield, petAge=23 Years: 10 Months, petType=Cat, foodTypeLamb=true, foodTypeChicken=true, foodTypeFish=false, toys=true";
        String result = instance.toString();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 2 of 2 toString method, of class Cat.
     */
    @Test
    public void testToString2() {
        System.out.println("toString");
        Cat instance = new Cat(105, "Bob", "07522746360", "111 My Ladys Road", "29 Years: 11 Months", "Cat", true, true, false, true);
        String expResult = "Pet{petID=105, ownerName=Bob, telephone=07522746360, address=111 My Ladys Road, petAge=29 Years: 11 Months, petType=Cat, foodTypeLamb=true, foodTypeChicken=true, foodTypeFish=false, toys=true";
        String result = instance.toString();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }
}
