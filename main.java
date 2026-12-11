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
        Library.loadBooks();
    } catch (IOException e) {
        // TODO Auto-generated catch block
        e.printStackTrace();
    }
    Library.getAllBooks();
    Library.getAllBooksWithKeyword();
    
        
    }
}
