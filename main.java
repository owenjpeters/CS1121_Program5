/**
 * The Library class. Handles storage and retrieval of books.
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
 * @author Al Schlosser
 * @email agschlos@mtu.edu
 *
 * @date 12/14/2026
 */

import java.io.IOException;

public class main {
    public static void main() throws IOException {
    //switched these to a user input to allow me to also use the function
    //changed it again so it works with all users            
    Library.loadBooks();
    Library.getBookById();

    //Library.getAllBooks();
    //Library.getAllBooksWithKeyword();
    //Library.getAllKeywords();
    //Library.getAllBooksWithTitleLike("word"); 
    //Library.getAllBooksByAuthor();
    }
}
