import java.util.*;

abstract class LibraryItem {
    String ID;
    String title;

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

class MemberNotFoundException extends Exception{
    MemberNotFoundException(String msg){
        super(msg);
    }
}

class ItemNotFoundException extends Exception{
    ItemNotFoundException(String msg){
        super(msg);
    }
}

class ItemNotAvailable extends Exception{
    ItemNotAvailable(String msg){
        super(msg);
    }
}

class BorrowLimitExceededException extends Exception{
    BorrowLimitExceededException(String msg){
        super(msg);
    }
}

class ItemNotOnLoanException extends Exception{
    ItemNotOnLoanException(String msg){
        super(msg);
    }
}

class InvalidInputException extends Exception{
    InvalidInputException(String msg){
        super(msg);
    }
}

interface Borrowable {
    int getFinePerDay();

}

class ReferenceBook extends LibraryItem {
    String author;

    ReferenceBook(String ID, String title, String author) {
        super(ID, title);
        this.author = author;
    }

    public String getType() {
        return "ReferenceBook";
    }
}

class Book extends LibraryItem implements Borrowable {
    String author;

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
    String issue;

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
    String ID;
    String name;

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

class Loan {
    LibraryItem item;
    Member member;
    int borrowDay;
    int dueDay;
    int finePerDay;
    public Loan(LibraryItem item,Member member,int borrowDay){
        this.item = item;
        this.member = member;
        this.borrowDay = borrowDay;
        this.dueDay = borrowDay + member.getLoanPeriod();
        if(item instanceof Borrowable ib){
            finePerDay = ib.getFinePerDay();
        }else finePerDay = 0;
    }

    public int daysLate(int today){
        if(today < dueDay) return 0;
        return today - dueDay;
    }

    public int fine(int today){
        return finePerDay * (daysLate(today));
    }
}

public class Library {
    Map<String,LibraryItem> items;
    Map<String,Member> members;
    Map<String,Loan> loans;
    int today = 0;
    
}
