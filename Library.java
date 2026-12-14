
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
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

public class Library {

    /*The Library class will contain the majority of your code. It will have one instance variable: a private list of books.

Your class should have 2 constructors. One constructor that accepts a list of books, and a default constructor. 
The constructor that accepts a list of books should create a clone of the list and store it in the instance variable. 
The default constructor should set the books instance variable to an empty list (not null). */
    // Constructor that builds the temp book list array from the input parameter .txt file
    static String libraryBooksTxt;
    static Book[] allBooks = new Book[213];

    private static int id;
    private static String title;
    private static String author;
    private static String keywords;

    static String[] Keywords;
    static String Author;

    static String keyword;
    static String bookNumStr;
    static int bookNum;
    static int skip;
    static int newLine;
    static int newLine2;
    static String intString;
    static boolean checker;

    static int keywordCount;
    static int[] bookList;
    static boolean validKeyword;

    static boolean validAuthor;
    static int authorCount;

//A method called loadBooks that, given the name of a file as an input parameter, will read and load all books in the file into the list.
    public static void loadBooks() throws IOException {
        bookNum = 0;
        skip = 4;
      
         Path pathToFile = Paths.get("librarybooks.txt");
    
            libraryBooksTxt = Files.readString(pathToFile.toAbsolutePath());
       
        for (int i = 0; i < 212; i++) {
            title = null;
            author = null;
            keywords = null;
            checker = false;
            int txtLength = libraryBooksTxt.length();
            for (int a = skip + 1; a < txtLength;) {

                intString = Integer.toString((i + 1));

                if (((libraryBooksTxt.charAt(a) == intString.charAt(0))) || i == 0) {

                    bookNumStr = Character.toString(libraryBooksTxt.charAt(a));
                    bookNum = (Integer.parseInt(bookNumStr)) - 1;
                    skip = a;

                    if (!(Character.isDigit(libraryBooksTxt.charAt(a + 1)))) {
                        break;
                    }
                    a++;

                    if (libraryBooksTxt.charAt(a) == intString.charAt(1)) {
                        bookNumStr = bookNumStr + libraryBooksTxt.charAt(a);
                        bookNum = (Integer.parseInt(bookNumStr)) - 1;
                        skip = a;

                        if (!(Character.isDigit(libraryBooksTxt.charAt(a + 1)))) {

                            break;
                        }

                        a++;

                        if (Character.isDigit(libraryBooksTxt.charAt(a))) {
                            skip = a;
                            bookNumStr = bookNumStr + libraryBooksTxt.charAt(a);
                            bookNum = (Integer.parseInt(bookNumStr)) - 1;

                            if ((bookNum) == (i)) {
                                break;
                            }

                        }

                    }
                } else {
                    a++;
                }
            }
            newLine = libraryBooksTxt.indexOf("\n", skip);
            newLine2 = libraryBooksTxt.indexOf("\n", newLine + 1);

            title = libraryBooksTxt.substring(newLine + 1, newLine2);

            newLine = libraryBooksTxt.indexOf("\n", newLine2);
            newLine2 = libraryBooksTxt.indexOf("\n", newLine + 1);

            author = libraryBooksTxt.substring(newLine + 1, newLine2);

            newLine = libraryBooksTxt.indexOf("\n", newLine2);
            newLine2 = libraryBooksTxt.indexOf("\n", newLine + 1);

            keywords = libraryBooksTxt.substring(newLine + 1, newLine2);

            skip = newLine2;

            System.out.println(bookNum + 1);
            /* 
for(int b = skip + 1; b<txtLength;b++){
int newLineIndex = libraryBooksTxt.indexOf(b);
}
             */

            allBooks[i] = new Book(i, title, author, keywords);

        }
        System.out.println("All books loaded");

    }
//A method called getAllBooks that returns a list of all books in the library. This should not be the list stored in your instance variable. It should be a copy of that list.

    public static void getAllBooks() {
        for (int i = 0; i < 212; i++) {

            if (id != -1) {
                id = (allBooks[i]).getId();
                title = (allBooks[i]).getTitle();
                author = (allBooks[i]).getAuthor();
                keywords = (allBooks[i]).getKeywords();
            }

            System.out.println(id + 1);
            System.out.println(title);
            System.out.println(author);
            System.out.println(keywords);

        }
    }
//A method called removeBook that, given a Book as an input parameter, removes it from your books list.

    public static void removeBook() {
        int bookInput;
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a book id: ");
        bookInput = scanner.nextInt();
        scanner.close();
        allBooks[bookInput] = null;

    }
//A method called getBookById that, given an id as an input parameter, returns the book that has that id.
// owen is a chud
    public static void getBookById() {
        int bookInput;
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the book's id: ");
        bookInput = scanner.nextInt();
        scanner.close();

       id = (allBooks[bookInput - 1 ]).getId();
        title = (allBooks[bookInput - 1]).getTitle();
        author = (allBooks[bookInput - 1]).getAuthor();
        keywords = (allBooks[bookInput - 1]).getKeywords();
        System.out.println(id + 1);
        System.out.println(title);
        System.out.println(author);
        System.out.println(keywords);
        

    }
//A method called getAllKeywords that returns a list of every keyword used in the library. It should not contain duplicates.

    public static void getAllKeywords() {
        List<String> allKeywords = new ArrayList<>();
        for (Book book : allBooks) {
            if (book != null && book.getKeywords() != null) {
                for (String kw : book.getKeywords().split(",")) {
                    String cleaned = kw.trim().toLowerCase();
                    if (!cleaned.isEmpty()) {
                        allKeywords.add(cleaned);
                    }
                }
            }
        }

        Set<String> uniqueKeywords = Set.copyOf(allKeywords);
        System.out.println(List.copyOf(uniqueKeywords));
    }
//A method called getAllBooksByAuthor that accepts an author’s full name as an input parameter and returns a list of all books that were written by that author. This search should not be case sensitive.

    public static void getAllBooksByAuthor() {
        validAuthor = false;
        while (true) {
            Scanner scanner = new Scanner(System.in);

            System.out.print("Enter an Author: ");
            author = scanner.next();
            author = author.toLowerCase();
            author = author.replaceAll("\\s+", "");

            for (int i = 0; i < 212; i++) {

                authorCount = 1;
                Author = ((allBooks[i]).getAuthor()).toLowerCase();
                Author = Author.replaceAll("\\s+", "");

                if (Author.contains(author)) {
                    validAuthor = true;
                    id = (allBooks[i]).getId();
                    title = (allBooks[i]).getTitle();
                    author = (allBooks[i]).getAuthor();
                    keywords = (allBooks[i]).getKeywords();

                    System.out.println(id);
                    System.out.println(title);
                    System.out.println(author);
                    System.out.println(keywords);
                }
            }
            if (validAuthor == false) {
                System.out.println("Enter a Valid Keyword");
            } else {
                scanner.close();
                break;
            }
            scanner.close();
        }
    }
//A method called getAllBooksWithKeyword that accepts a keyword as an input parameter and returns a list of all books that have that keyword associated with them. This search should not be case sensitive.

    public static void getAllBooksWithKeyword() {
        validKeyword = false;
        while (true) {

            Scanner scanner = new Scanner(System.in);

            System.out.print("Enter a Keyword: ");
            keyword = scanner.next();
            keyword = keyword.toLowerCase();
            keyword = keyword.replaceAll("\\s+", "");

            for (int i = 0; i < 212; i++) {

                keywordCount = 1;
                keywords = ((allBooks[i]).getKeywords()).toLowerCase();
                keywords = keywords.replaceAll("\\s+", "");

                if (keywords.contains(keyword)) {

                    validKeyword = true;
                    id = (allBooks[i]).getId();
                    title = (allBooks[i]).getTitle();
                    author = (allBooks[i]).getAuthor();
                    keywords = (allBooks[i]).getKeywords();

                    System.out.println(id);
                    System.out.println(title);
                    System.out.println(author);
                    System.out.println(keywords);
                }

            }
            if (validKeyword == false) {
                System.out.println("Enter a Valid Keyword");
            } else {
                scanner.close();
                break;
            }
            scanner.close();
        }

    }
//A method called getAllBooksWithTitleLike that accepts a search string as an input parameter and returns a list of all books that contain the search term in the title. This search should not be case sensitive.

    public static void getAllBooksWithTitleLike() {
        String searchTerm;
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a search term: ");
        searchTerm = scanner.next();
        scanner.close();
        if (searchTerm == null) {
            throw new IllegalArgumentException("INVALID INPUT");
        }

        List<Book> matches = new ArrayList<>();
        String keyword = searchTerm.toLowerCase().trim();

        for (int i = 0; i < allBooks.length; i++) {
            Book book = allBooks[i];
            if (book != null && book.getTitle() != null
                    && book.getTitle().toLowerCase().contains(keyword)) {
                matches.add(book);
                int id = book.getId();
                String title = book.getTitle();
                String author = book.getAuthor();
                String keywords = book.getKeywords();
                System.out.println(id);
                System.out.println(title);
                System.out.println(author);
                System.out.println(keywords);
                System.out.println();  // blank line between books
            }
        }
        if (matches.isEmpty()) {
            System.out.println("No books found containing \"" + searchTerm + "\".");
        }
    }
}
