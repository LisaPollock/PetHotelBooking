package week8;

/**
 * The Borrower class is a object class to create library user instances It
 * requires a lib number and a name for instantiation
 *
 * @author patrick mooney
 * @since 10/03/25
 * @version 2.1
 */
public class Borrower {

    //instance variables
    private String name;
    private String libraryNum;
    private int maxBooks;
    private int currentBooks;
    //class variable
    private static int count = 0;
    private static String libName = "Cental";

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getCurrentBooks() {
        return currentBooks;
    }

    //fields
    public void setCurrentBooks(int currentBooks) {
        this.currentBooks = currentBooks;
    }

    public static void changeName(String name) {
        //currentBooks = 99;
        libName = name;
    }

    public Borrower(String name, String libraryNum) {
        this.name = name;
        this.libraryNum = libraryNum;
        this.currentBooks = 0;
        maxBooks = 3;
        count++;
    }

    public String outputInfo() {
        return this.displayDetails();
    }

    /**
     * The diplsayDetails method returns information about a library member
     *
     * @return String
     */
    public String displayDetails() {
        String details = libName + " Library Member\n";
        details += "Name:" + name + "\n";
        details += "Lib Num:" + libraryNum + "\n";
        details += "Max: " + maxBooks + "\t";
        details += " Out on loan: " + currentBooks + "\n";

        return details;
    }//displayDetails

    /**
     * Method to change the library user's name
     *
     * @param newname - String
     */
    public void amendName(String newname) {
        name = newname;
    }//amendName

    public void amendLimit(int limit) {
        maxBooks = limit;
    }//amendLimit

    public boolean borrowBook() {
        if (currentBooks < maxBooks) {
            currentBooks++;
            return true;
        } else {
            return false;
        }
    }//borrowBook

    public boolean returnBook() {
        if (currentBooks > 0) {
            currentBooks = currentBooks - 1;
            return true;
        } else {
            return false;
        }

    }//returnBook

    public static int getCount() {
        return count;
    }//getCount

}//class
