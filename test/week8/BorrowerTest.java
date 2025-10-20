/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package week8;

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
public class BorrowerTest {

    public BorrowerTest() {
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
     * Test of changeName method, of class Borrower.
     */
    @Test
    public void testChangeName() {
        System.out.println("changeName");
        String name = "";
        Borrower.changeName(name);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of outputInfo method, of class Borrower.
     */
    @Test
    public void testOutputInfo() {
        System.out.println("outputInfo");
        Borrower instance = null;
        String expResult = "";
        String result = instance.outputInfo();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of displayDetails method, of class Borrower.
     */
    @Test
    public void testDisplayDetails() {
        System.out.println("displayDetails");
        Borrower instance = null;
        String expResult = "";
        String result = instance.displayDetails();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of displayDetails method, of class Borrower.
     */
    @Test
    public void testDisplayDetails2() {
        System.out.println("displayDetails");
        Borrower instance = new Borrower("Martin", "M123");

        String expResult = "Cental Library Member\nName:Martin\nLib Num:M123\n";
        expResult += "Max: 3\t Out on loan: 0\n";
        String result = instance.displayDetails();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
    }

    /**
     * Test of amendName method, of class Borrower.
     */
    @Test
    public void testAmendName() {
        System.out.println("amendName");
        String newname = "";
        Borrower instance = null;
        instance.amendName(newname);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of amendLimit method, of class Borrower.
     */
    @Test
    public void testAmendLimit() {
        System.out.println("amendLimit");
        int limit = 0;
        Borrower instance = null;
        instance.amendLimit(limit);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of borrowBook method, of class Borrower.
     */
    @Test
    public void testBorrowBook() {
        System.out.println("borrowBook");
        Borrower instance = null;
        boolean expResult = false;
        boolean result = instance.borrowBook();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of returnBook method, of class Borrower.
     */
    @Test
    public void testReturnBook() {
        System.out.println("returnBook");
        Borrower instance = null;
        boolean expResult = false;
        boolean result = instance.returnBook();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of getCount method, of class Borrower.
     */
    @Test
    public void testGetCount() {
        System.out.println("getCount");
        int expResult = 0;
        int result = Borrower.getCount();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of getCurrentBooks method, of class Borrower.
     */
    @Test
    public void testGetCurrentBooks() {
        System.out.println("getCurrentBooks");
        Borrower instance = new Borrower("Martin", "M123");
        int expResult = 0;
        int result = instance.getCurrentBooks();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.

    }

    /**
     * Test 2 of getCurrentBooks method, of class Borrower.
     */
    @Test
    public void testGetCurrentBooks2() {
        System.out.println("getCurrentBooks");
        Borrower instance = new Borrower("Martin", "M123");
        int expResult = 2;
        instance.borrowBook();
        instance.borrowBook();
        int result = instance.getCurrentBooks();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.

    }

    /**
     * Test of setCurrentBooks method, of class Borrower.
     */
    @Test
    public void testSetCurrentBooks() {
        System.out.println("setCurrentBooks");
        int currentBooks = 0;
        Borrower instance = null;
        instance.setCurrentBooks(currentBooks);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of getName method, of class Borrower.
     */
    @Test
    public void testGetName() {
        System.out.println("getName");
        Borrower instance = new Borrower("Martin", "M123");
        String expResult = "Martin";
        String result = instance.getName();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
    }

    /**
     * Test of setName method, of class Borrower.
     */
    @Test
    public void testSetName() {
        System.out.println("setName");
        String name = "";
        Borrower instance = null;
        instance.setName(name);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of setName method, of class Borrower.
     */
    @Test
    public void testSetName2() {
        System.out.println("setName");
        String name = "Lisa";
        Borrower instance = new Borrower("Martin", "M123");
        instance.setName(name);
        String result = instance.getName();
        assertEquals("Lisa", result);
        // TODO review the generated test code and remove the default call to fail.

    }

}
