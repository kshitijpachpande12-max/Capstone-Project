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
