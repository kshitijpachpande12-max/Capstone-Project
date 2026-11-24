abstract class LibraryItem {
    private String ID;
    private String title;

    protected LibraryItem(String id, String title) {
        this.ID = id;
        this.title = title;
    }

    public String getID() {
        return ID;
    }

    public String getTitle() {
        return title;
    }

    abstract public String getType();
}

interface Borrowable {
    int getFinePerDay();

}

class ReferenceBook extends LibraryItem {
    private String author;

    ReferenceBook(String ID, String title, String author) {
        super(ID, title);
        this.author = author;
    }

    public String getType() {
        return "ReferenceBook";
    }
}

class Book extends LibraryItem implements Borrowable {
    private String author;

    Book(String ID, String title, String author) {
        super(ID, title);
        this.author = author;
    }

    public String getType() {
        return "Book";
    }

    public int getFinePerDay() {
        return 2;
    }
}

class Magazine extends LibraryItem implements Borrowable {
    private String issue;

    Magazine(String ID, String title, String issue) {
        super(ID, title);
        this.issue = issue;
    }

    public String getType() {
        return "Magazine";
    }

    public int getFinePerDay() {
        return 1;
    }
}

abstract class Member {
    private String ID;
    private String name;

    protected Member(String ID, String name) {
        this.ID = ID;
        this.name = name;
    }

    public String getID(){
        return ID;
    }

    public String getName(){
        return name;
    }

    public abstract int getMaxItems();
    public abstract int getLoanPeriod(); 
}

class Student extends Member{
    Student(String ID,String name){
        super(ID, name);
    }

    public int getMaxItems(){
        return 3;
    }

    public int getLoanPeriod(){
        return 14;
    }
}

class Staff extends Member{
    Staff(String ID,String name){
        super(ID, name);
    }

    public int getMaxItems(){
        return 4;
    }

    public int getLoanPeriod(){
        return 21;
    }
}

class Faculty extends Member{
    Faculty(String ID,String name){
        super(ID, name);
    }

    public int getMaxItems(){
        return 5;
    }

    public int getLoanPeriod(){
        return 30;
    }
}

public class Library {

}
