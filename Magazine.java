import java.util.*;

class Magazine extends LibraryItem implements Borrowable {
    String issue;
    boolean borrowed = false;
    Queue<Member> reservations;

    Magazine(String ID, String title, String issue) {
        super(ID, title);
        this.issue = issue;
        reservations = new ArrayDeque<>();
    }

    public String getType() {
        return "MAGAZINE";
    }

    public int getFinePerDay() {
        return 1;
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