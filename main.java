import java.io.IOException;

/**
 * The main class. Used for testing of our other classes. 
 * 
 * @author Owen Petersen
 * @email ojpeters@mtu.edu
 * 
 * @author Cruz Gomez
 * @email @cjgomez@mtu.edu
 * 
 * @author Seth Perry
 * @email sperry@mtu.edu
 * 
 * @date 12/7/2026
 */
public class main {
    public static void main() {
    try {
        //switched these to a user input to allow me to also use the function
        //Library.loadBooks("C:\\Users\\cjgomez\\Documents\\CS1121\\CS1121_Program5\\librarybooks.txt");
        Library.loadBooks("C:\\Users\\owenj\\Desktop\\College\\MTU\\CS1121_Program5\\librarybooks.txt");
    } catch (IOException e) {
        // TODO Auto-generated catch block
        e.printStackTrace();
    }
    //Library.getAllBooks();
    //Library.getAllBooksWithKeyword();
    
    //Library.getAllKeywords();
    //Library.getAllBooksWithTitleLike("word"); 
    }
}
