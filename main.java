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
        //changed it again so it works with all users            
        Library.loadBooks();
    } 
    catch (IOException e) {
        e.printStackTrace();
    }
    Library.getBookById();
    
    //Library.getAllBooks();
    //Library.getAllBooksWithKeyword();
    //Library.getAllKeywords();
    //Library.getAllBooksWithTitleLike("word"); 
    //Library.getAllBooksByAuthor();
    }
}
