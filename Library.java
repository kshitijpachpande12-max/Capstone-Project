import java.util.*;

abstract class LibraryItem {
    String ID;
    String title;
    boolean borrowed = false;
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

    public boolean getStatus(){
        return borrowed;
    }

    public void setBorrowed(){
        borrowed = true;
    }

    public void returned(){
        borrowed = false;
    }

    abstract public String getType();
}

class LibraryException extends Exception{
    LibraryException(String msg){
        super(msg);
    }
}

class MemberNotFoundException extends LibraryException{
    MemberNotFoundException(String msg){
        super(msg);
    }
}

class ItemNotFoundException extends LibraryException{
    ItemNotFoundException(String msg){
        super(msg);
    }
}

class ItemNotAvailable extends LibraryException{
    ItemNotAvailable(String msg){
        super(msg);
    }
}

class BorrowLimitExceededException extends LibraryException{
    BorrowLimitExceededException(String msg){
        super(msg);
    }
}

class ItemNotOnLoanException extends LibraryException{
    ItemNotOnLoanException(String msg){
        super(msg);
    }
}

class InvalidInputException extends LibraryException{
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
    int numberOfBorrowedItems = 0;


    protected Member(String ID, String name) {
        this.ID = ID;
        this.name = name;
    }

    public int getNumberOfBorrowedItems(){
        return numberOfBorrowedItems;
    }

    public void Borrowed(){
        numberOfBorrowedItems++;
    }

    public void returned(){
        numberOfBorrowedItems--;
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

    public int getDueDay(){
        return dueDay;
    }

    public Member getMember(){
        return member;
    }

    public LibraryItem getItem(){
        return item;
    }
}

public class Library {
    Map<String,LibraryItem> items;
    Map<String,Member> members;
    Map<String,Loan> loans;
    int today = 0;
    
    public Library(){
        items = new HashMap<>();
        members = new HashMap<>();
        loans = new HashMap<>();
    }

    public void addItem(LibraryItem item){
         items.put(item.getID(), item);
    }

    public void addMember(Member member){
        members.put(member.getID(), member);
    }

    public int borrow(String memberID, String itemID) throws LibraryException{
        if(!items.containsKey(itemID)){
            throw new ItemNotFoundException("item " + itemID + " not found");
        }
        
        if(!members.containsKey(memberID)){
            throw new MemberNotFoundException("member " + memberID + " not found");
        }
        LibraryItem item = items.get(itemID);
        Member member = members.get(memberID);
        if(!(item instanceof Borrowable)){
            throw new ItemNotAvailable(itemID + " cannot be borrowed");
        }
        if(item.getStatus()){
            throw new ItemNotAvailable(itemID + " is on loan");
        }
        if(member.getNumberOfBorrowedItems() == member.getMaxItems()){
            throw new BorrowLimitExceededException(memberID + " has reached the limit of " + member.getMaxItems());
        }
        loans.put(itemID, new Loan(item, member, today));
        item.setBorrowed();
        member.Borrowed();
        return loans.get(itemID).getDueDay();
    }

    public int returnItem(String itemID) throws LibraryException{
        if(!items.containsKey(itemID)){
            throw new ItemNotFoundException("item " + itemID + " not found");
        }
        LibraryItem item = items.get(itemID);
        if(!item.getStatus()){
            throw new ItemNotOnLoanException(itemID + "is not on loan");
        }
        Loan loan = loans.get(itemID);
        int fine = loan.fine(today);
        loan.getMember().returned();
        loan.getItem().returned();
        loans.remove(itemID);
        return fine;
    }

    public void advance(int days){
        today+=days;
    }

    public List<LibraryItem> search(String title){
        List<LibraryItem> result = new ArrayList<>();
        for(LibraryItem item : items.values()){
            if(item.getTitle().toLowerCase().contains(title)){
                result.add(item);
            }
        }
        result.sort(Comparator.comparing(t -> t.getTitle()));
        return result;
    }

    public List<Loan> loansOf(String memberID){
        List<Loan> result = new ArrayList<>();
        for(Loan loan: loans.values()){
            if(loan.getMember().getID() == memberID){
                result.add(loan);
            }
        }
        result.sort(
        Comparator.comparing((Loan t) -> t.getDueDay()).thenComparing(t -> t.getItem().getID()));
        return result;
    }

    public List<Loan> overdue(){
        List<Loan> result= new ArrayList<>();
        for(Loan l : loans.values()){
            if(l.getDueDay() > today){
                result.add(l);
            }
        }
        result.sort(Comparator.comparing((Loan t)->t.getDueDay()).thenComparing((Loan t)-> t.getItem().getID()));
        return result;
    }

    public List<LibraryItem> inventory(){
        List<LibraryItem> result = new ArrayList<>();
        result = items.values().stream().sorted(Comparator.comparing((LibraryItem t)->t.getID())).toList();
        return result;
    }
}
