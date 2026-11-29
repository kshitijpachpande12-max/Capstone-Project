import java.util.*;

class Book extends LibraryItem implements Borrowable {
    String author;
    boolean borrowed = false;
    Queue<Member> reservations;
    Book(String ID, String title, String author) {
        super(ID, title);
        this.author = author;
        reservations = new ArrayDeque<>();
    }

    public String getType() {
        return "BOOK";
    }

    public int getFinePerDay() {
        return 2;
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

    public boolean getStatus(){
        return borrowed;
    }

    public void setBorrowed(){
        borrowed = true;
    }

    public void returned(){
        borrowed = false;
    }

}