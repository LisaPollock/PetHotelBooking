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
public class RabbitTest {

    public RabbitTest() {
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
     * Test 1 of 2 isCarrots method, of class Rabbit.
     */
    @Test
    public void testIsCarrots() {
        System.out.println("isCarrots");
        Rabbit instance = new Rabbit(101, "Lisa", "07522746360", "111 My Ladys Road", "4 Years: 5 Months", "Rabbit", true, false);
        boolean expResult = true;
        boolean result = instance.isCarrots();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 2 of 2 isCarrots method, of class Rabbit.
     */
    @Test
    public void testIsCarrots2() {
        System.out.println("isCarrots");
        Rabbit instance = new Rabbit(107, "Paddy", "02890265000", "Millfield", "7 Years: 2 Months", "Rabbit", false, true);
        boolean expResult = false;
        boolean result = instance.isCarrots();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 1 of 2 setCarrots method, of class Rabbit.
     */
    @Test
    public void testSetCarrots() {
        System.out.println("setCarrots");
        boolean carrots = false;
        Rabbit instance = new Rabbit(101, "Lisa", "07522746360", "111 My Ladys Road", "4 Years: 5 Months", "Rabbit", true, false);
        instance.setCarrots(carrots);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 2 of 2 setCarrots method, of class Rabbit.
     */
    @Test
    public void testSetCarrots2() {
        System.out.println("setCarrots");
        boolean carrots = true;
        Rabbit instance = new Rabbit(107, "Paddy", "02890265000", "Millfield", "7 Years: 2 Months", "Rabbit", false, true);
        instance.setCarrots(carrots);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 1 of 2 isLettuce method, of class Rabbit.
     */
    @Test
    public void testIsLettuce() {
        System.out.println("isLettuce");
        Rabbit instance = new Rabbit(101, "Lisa", "07522746360", "111 My Ladys Road", "4 Years: 5 Months", "Rabbit", true, false);
        boolean expResult = false;
        boolean result = instance.isLettuce();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 2 of 2 isLettuce method, of class Rabbit.
     */
    @Test
    public void testIsLettuce2() {
        System.out.println("isLettuce");
        Rabbit instance = new Rabbit(107, "Paddy", "02890265000", "Millfield", "7 Years: 2 Months", "Rabbit", false, true);
        boolean expResult = true;
        boolean result = instance.isLettuce();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 1 of 2 setLettuce method, of class Rabbit.
     */
    @Test
    public void testSetLettuce() {
        System.out.println("setLettuce");
        boolean lettuce = true;
        Rabbit instance = new Rabbit(101, "Lisa", "07522746360", "111 My Ladys Road", "4 Years: 5 Months", "Rabbit", true, false);
        instance.setLettuce(lettuce);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 2 of 2 setLettuce method, of class Rabbit.
     */
    @Test
    public void testSetLettuce2() {
        System.out.println("setLettuce");
        boolean lettuce = false;
        Rabbit instance = new Rabbit(107, "Paddy", "02890265000", "Millfield", "7 Years: 2 Months", "Rabbit", false, true);
        instance.setLettuce(lettuce);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 1 of 2 toString method, of class Rabbit.
     */
    @Test
    public void testToString() {
        System.out.println("toString");
        Rabbit instance = new Rabbit(101, "Lisa", "07522746360", "111 My Ladys Road", "4 Years: 5 Months", "Rabbit", true, false);
        String expResult = "Rabbit{carrots=true, lettuce=false}";
        String result = instance.toString();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test 2 of 2 toString method, of class Rabbit.
     */
    @Test
    public void testToString2() {
        System.out.println("toString");
        Rabbit instance = new Rabbit(107, "Paddy", "02890265000", "Millfield", "7 Years: 2 Months", "Rabbit", false, true);
        String expResult = "Rabbit{carrots=false, lettuce=true}";
        String result = instance.toString();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }
}
