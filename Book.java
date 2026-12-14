/**
 * The book class. Holds a title, author, integer id, and a list of keywords for use in the library class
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
public class Book {
/*Create a book class to hold a title, an author, an integer id, and a list of keywords. 
The class should be implemented with a default (empty) constructor and a constructor that accepts all variables as its arguments. 
All instance variables should be private, and you should create getters and setters for each. */   
        private int id;
        private String title;
        private String author;
        private String keywords;

        // Constructor to initialize a Book object
        
        public Book(int id, String title, String author, String keywords) {
            this.id = id;
            this.title = title;
            this.author = author;
            this.keywords = keywords;
        }

        

        public int getId(){
           return this.id;
        }
        public void setId(int id){
            this.id = id; 
        }

        public String getTitle(){
           return this.title;
        }
        public void setTitle(String title){
            this.title = title; 
        }

        public String getAuthor(){
           return this.author;
        }
        public void setAuthor(String author){
            this.author = author; 
        }
        
        public String getKeywords(){
           return this.keywords;
        }
        public void setKeywords(String keywords){
            this.keywords = keywords; 
        }

        
    
    }
