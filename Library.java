import java.util.*;

abstract class LibraryItem {
    String ID;
    String title;
    boolean borrowed = false;
    Queue<Member> reservations;
    protected LibraryItem(String id, String title) {
        this.ID = id;
        this.title = title;
        reservations = new ArrayDeque<>();
    }

    public String getID() {
        return ID;
    }

    public void reserve(Member member){
        reservations.add(member);
    }

    public Member getNext(){
        Iterator<Member> it = reservations.iterator();
        while(it.hasNext()){
            Member member = it.next();
            if(member.getMaxItems() - member.getNumberOfBorrowedItems() != 0) {
                it.remove();
                return member;
            }
        }
        return null;
    }

    public boolean hasReserved(Member member){
        return reservations.contains(member);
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

class ReservationNotAllowed extends  LibraryException{
    ReservationNotAllowed(String msg){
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
        return "REFERENCEBOOK";
    }
}

class Book extends LibraryItem implements Borrowable {
    String author;

    Book(String ID, String title, String author) {
        super(ID, title);
        this.author = author;
    }

    public String getType() {
        return "BOOK";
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
        return "MAGAZINE";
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
    static Map<String,LibraryItem> items = new HashMap<>();
    static Map<String,Member> members = new HashMap<>();
    static Map<String,Loan> loans = new HashMap<>();
    static int today = 0;

    static public void addItem(LibraryItem item){
         items.put(item.getID(), item);
    }

    static public void addMember(Member member){
        members.put(member.getID(), member);
    }

    static public int borrow(String memberID, String itemID) throws LibraryException{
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

    static public int returnItem(String itemID) throws LibraryException{
        if(!items.containsKey(itemID)){
            throw new ItemNotFoundException("item " + itemID + " not found");
        }
        LibraryItem item = items.get(itemID);
        if(!item.getStatus()){
            throw new ItemNotOnLoanException(itemID + " is not on loan");
        }
        Loan loan = loans.get(itemID);
        int fine = loan.fine(today);
        loan.getMember().returned();
        loan.getItem().returned();
        loans.remove(itemID);
        return fine;
    }

    static public void advance(int days){
        today+=days;
    }

    static public List<LibraryItem> search(String title){
        List<LibraryItem> result = new ArrayList<>();
        for(LibraryItem item : items.values()){
            if(item.getTitle().toLowerCase().contains(title.toLowerCase())){
                result.add(item);
            }
        }
        result.sort(Comparator.comparing(t -> t.getTitle()));
        return result;
    }

    static public List<Loan> loansOf(String memberID){
        List<Loan> result = new ArrayList<>();
        for(Loan loan: loans.values()){
            if(loan.getMember().getID().equals(memberID)){
                result.add(loan);
            }
        }
        result.sort(
        Comparator.comparing((Loan t) -> t.getDueDay()).thenComparing(t -> t.getItem().getID()));
        return result;
    }

    static public List<Loan> overdue(){
        List<Loan> result= new ArrayList<>();
        for(Loan l : loans.values()){
            if(l.getDueDay() < today){
                result.add(l);
            }
        }
        result.sort(Comparator.comparing((Loan t)->t.getDueDay()).thenComparing((Loan t)-> t.getItem().getID()));
        return result;
    }

    static public List<LibraryItem> inventory(){
        List<LibraryItem> result = new ArrayList<>();
        result = items.values().stream().sorted(Comparator.comparing((LibraryItem t)->t.getID())).toList();
        return result;
    }

    static public void reserve(String memberID,String itemId) throws LibraryException{
        if(!members.containsKey(memberID)) throw new MemberNotFoundException("member " + memberID + " not found");
        Member member = members.get(memberID);
        if(!items.containsKey(itemId)) throw new ItemNotFoundException("item " + itemId + " not found");
        LibraryItem item = items.get(itemId);
        if(!(item instanceof Borrowable)) throw new ItemNotAvailable(itemId + " cannot be borrowed");
        if(!item.getStatus()) throw new ReservationNotAllowed(itemId + " is available");
        if(loans.get(itemId).getMember() == member) throw new ReservationNotAllowed(memberID + " already has " + itemId);
        if(item.hasReserved(member)) throw new ReservationNotAllowed(memberID + " already reserved " + itemId);
        item.reserve(member);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while(sc.hasNextLine()){
            String[] cmd = sc.nextLine().split("\\|");
            switch (cmd[0].toUpperCase()) {
                case "ADD_BOOK":
                    try {
                        if(cmd.length !=4) throw new InvalidInputException("Unknown Command: Please try with proper command");
                        addItem(new Book(cmd[1], cmd[2], cmd[3]));
                        System.out.println("OK");
                    } catch (LibraryException e) {
                        System.out.print("ERROR ");
                        System.out.println(e.getMessage());
                    }
                    break;
                
                case "ADD_MAGAZINE":
                    try {
                        if(cmd.length !=4) throw new InvalidInputException("Unknown Command: Please try with proper command");
                        addItem(new Magazine(cmd[1], cmd[2], cmd[3]));
                        System.out.println("OK");
                    } catch (LibraryException e) {
                        System.out.print("ERROR ");
                        System.out.println(e.getMessage());
                    }
                    break;
                
                case "ADD_REFERENCE":
                    try {
                        if(cmd.length !=4) throw new InvalidInputException("Unknown Command: Please try with proper command");
                        addItem(new ReferenceBook(cmd[1], cmd[2], cmd[3]));
                        System.out.println("OK");
                    } catch (LibraryException e) {
                        System.out.print("ERROR ");
                        System.out.println(e.getMessage());
                    }
                    break;

                case "ADD_MEMBER":
                    try {
                        if(cmd.length !=4) throw new InvalidInputException("Unknown Command: Please try with proper command");
                        switch (cmd[3].toUpperCase()) {
                            case "STUDENT":
                                addMember(new Student(cmd[1], cmd[2]));
                                break;
                            case "STAFF":
                                addMember(new Staff(cmd[1], cmd[2]));
                                break;
                            case "FACULTY":
                                addMember(new Faculty(cmd[1], cmd[2]));
                                break;
                            default:
                                throw new InvalidInputException("Please choose a valid member type");
                        }
                        System.out.println("OK");
                    } catch (LibraryException e) {
                        System.out.print("ERROR ");
                        System.out.println(e.getMessage());
                    }
                    break;
                
                case "BORROW":
                    try {
                        if(cmd.length!=3)throw new InvalidInputException("Unknown Command: Please try with proper command");
                        int c = borrow(cmd[1], cmd[2]);
                        System.out.println("OK due on day " + c);
                    } catch (LibraryException e) {
                        System.out.print("ERROR ");
                        System.out.println(e.getMessage());
                    }
                    break;

                case "RETURN":
                    try {
                        if(cmd.length!=2) throw new InvalidInputException("Unknown Command: Please try with proper command");
                        int c = returnItem(cmd[1]);
                        System.out.print("OK fine " + c);
                        LibraryItem item = items.get(cmd[1]);
                        Member member = item.getNext();
                        if(member == null){
                            System.out.println();
                        }else{
                            int d = borrow(member.getID(), cmd[1]);
                            System.out.println(", issued to" + member.getID() + " due on day " + d);
                        }
                    } catch (LibraryException e) {
                        System.out.print("ERROR ");
                        System.out.println(e.getMessage());
                    }
                    break;

                case "ADVANCE":
                    try {
                        if(cmd.length!=2) throw new InvalidInputException("Unknown Command: Please try with proper command");
                        int c = Integer.parseInt(cmd[1]);
                        advance(c);
                        System.out.println("OK today is day " + today);
                    } catch (LibraryException e) {
                        System.out.print("ERROR ");
                        System.out.println(e.getMessage());
                    }catch (Exception e){
                        System.out.print("ERROR ");
                        System.out.println("Please enter valid number of days to advance");
                    }
                    break;
                
                case "SEARCH":
                    try {
                        if(cmd.length!=2) throw new InvalidInputException("Unknown Command: Please try with proper command");
                        List<LibraryItem> result = search(cmd[1]);
                        if(result.size()==0) {System.out.println("NONE");break;}
                        result.forEach(t -> System.out.println(t.getID() + "|" + t.getType() + "|" + t.getTitle()));
                    } catch (LibraryException e) {
                        System.out.print("ERROR ");
                        System.out.println(e.getMessage());
                    }
                    break;

                case "LOANS":
                    try {
                        if(cmd.length!=2) throw new InvalidInputException("Unknown Command: Please try with proper command");
                        List<Loan> result = loansOf(cmd[1]);
                        if(result.size()==0) {System.out.println("NONE");break;}
                        result.forEach(t->System.out.println(t.getItem().getID() + "|" + t.getItem().getTitle() + "|" + t.getDueDay()));
                    } catch (LibraryException e) {
                        System.out.print("ERROR ");
                        System.out.println(e.getMessage());
                    }
                    break;

                case "OVERDUE":
                    try {
                        if(cmd.length!=1) throw new InvalidInputException("Unknown Command: Please try with proper command");
                        List<Loan> result = overdue();
                        if(result.size()==0) {System.out.println("NONE");break;}
                        result.forEach(t->System.out.println(t.getItem().getID() + "|" + t.getMember().getID() + "|" + t.daysLate(today) + "|" + t.fine(today)));
                    } catch (LibraryException e) {
                        System.out.print("ERROR ");
                        System.out.println(e.getMessage());
                    }
                    break;
                
                case "INVENTORY":
                    try {
                        if(cmd.length!=1) throw new InvalidInputException("Unknown Command: Please try with proper command");
                        List<LibraryItem> result = inventory();
                        if(result.size()==0) {System.out.println("NONE");break;}
                        for(LibraryItem item : result){
                            if(item instanceof Borrowable){
                                if(item.getStatus()){
                                    System.out.println(item.getID() + "|" + item.getType() + "|ON_LOAN|" + loans.get(item.getID()).getMember().getID());
                                }else{
                                    System.out.println(item.getID() + "|" + item.getType() + "|AVAILABLE");
                                }
                            }else{
                                System.out.println(item.getID() + "|" + item.getType() + "|NOT_BORROWABLE");
                            }
                        }
                    } catch (LibraryException e) {
                        System.out.print("ERROR ");
                        System.out.println(e.getMessage());
                    }
                    break;

                case "RESERVE":
                    try {
                        if(cmd.length!=3) throw new InvalidInputException("Unknown Command: Please try with proper command");
                        reserve(cmd[1], cmd[2]);
                        System.out.println("OK reserved");
                    } catch (Exception e) {
                        System.out.print("ERROR ");
                        System.out.println(e.getMessage());
                    }
                    break;

                default:
                    System.out.print("ERROR ");
                    System.out.println("Unknown Command: Please try with proper command");
                    break;
            }
        }
        sc.close();
    }
}