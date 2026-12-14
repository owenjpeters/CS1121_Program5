import java.io.IOException;
import java.util.Scanner;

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
 * @author Al Schlosser
 * @email agschlos@mtu.edu
 *
 * @date 12/14/2026
 */
public class main {
    public static void main() {
    
    while(true){
        try {
        //switched these to a user input to allow me to also use the function
        //changed it again so it works with all users
            
        Library.loadBooks();
    } catch (IOException e) {
        // TODO Auto-generated catch block
        e.printStackTrace();
    }
        Scanner scanner = new Scanner(System.in);

        System.out.println("1 = getAllBooks");
        System.out.println("2 = removeBook");
        System.out.println("3 = getBookById");
        System.out.println("4 = getAllKeywords");
        System.out.println("5 = getAllBooksByAuthor");
        System.out.println("6 = getAllBooksWithKeyword");
        System.out.println("7 = getAllBooksWithTitleLike");
       int choice = scanner.nextInt();
        switch(choice){
        case(1):
        {
        Library.getAllBooks();
        break;
        }
        case(2):{
        Library.removeBook();
        break;
        }
        case(3):{
        Library.getBookById();
        break;
        }
        case(4):{
        Library.getAllKeywords();
        break;
        }
        case(5):{
        Library.getAllBooksByAuthor();
        break;
        }
        case(6):{
        Library.getAllBooksWithKeyword();
        break;
        }
        case(7):{
        Library.getAllBooksWithTitleLike();
        break;

        }
        default:{
        System.out.println("please enter a valid number");
        }
    
    } 
    scanner.close(); 
    break;
}
}
}
