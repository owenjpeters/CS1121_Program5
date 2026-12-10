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
 * @date 12/7/2026
 */
import java.util.Collection;
import java.util.Scanner;
import java.util.List;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;

public class Library{

/*The Library class will contain the majority of your code. It will have one instance variable: a private list of books.

Your class should have 2 constructors. One constructor that accepts a list of books, and a default constructor. 
The constructor that accepts a list of books should create a clone of the list and store it in the instance variable. 
The default constructor should set the books instance variable to an empty list (not null). */  
        // Constructor that builds the temp book list array from the input parameter .txt file
 static String libraryBooksTxt;
static Book[] allBooks = new Book[212];
 static String title;
 static String author;
 static String keywords;

        public Library(String filePath) {
            ArrayList tempBookList = new ArrayList();
            Scanner bookScanner = new Scanner(filePath);
                while (bookScanner.hasNextLine()) {
                    tempBookList.add(bookScanner.nextLine());
                }
        }

//A method called loadBooks that, given the name of a file as an input parameter, will read and load all books in the file into the list.
public static void loadBooks() throws IOException{

libraryBooksTxt = Files.readString(Path.of("C:\\Users\\cjgomez\\Documents\\CS1121\\CS1121_Program5\\librarybooks.txt"));
for(int i = 0; i < 212; i++){
    

//    allBooks[i]  = new Book(i, title, author, keywords);


     

}

}
//A method called getAllBooks that returns a list of all books in the library. This should not be the list stored in your instance variable. It should be a copy of that list.
public void getAllBooks(){
    for(int i =0; i < 212; i++){

//System.out.println(allBooks[i].get);

    }
}
//A method called removeBook that, given a Book as an input parameter, removes it from your books list.
public void removeBook(String book){
//tempBookList.remove(book);
}
//A method called getBookById that, given an id as an input parameter, returns the book that has that id.
public void getBookById(){

}
//A method called getAllKeywords that returns a list of every keyword used in the library. It should not contain duplicates.
//HINT: You can remove duplicates from a list by converting the list to a Set, then back into a list. Set.copyOf(Collection coll) will create a Set that contains all elements in a given class in the collection library. A similar method exists for Lists.
public void getAllKeywords(){

}
//A method called getAllBooksByAuthor that accepts an author’s full name as an input parameter and returns a list of all books that were written by that author. This search should not be case sensitive.
public void getAllBooksByAuthor(){

}
//A method called getAllBooksWithKeyword that accepts a keyword as an input parameter and returns a list of all books that have that keyword associated with them. This search should not be case sensitive.
public void getAllBooksWithKeyword(){

}
//A method called getAllBooksWithTitleLike that accepts a search string as an input parameter and returns a list of all books that contain the search term in the title. This search should not be case sensitive.
public void getAllBooksWithTitleLike(){
    
}
}
