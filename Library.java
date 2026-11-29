import java.util.*;

public class Library {
     Map<String,LibraryItem> items = new HashMap<>();
     Map<String,Member> members = new HashMap<>();
     Map<String,Loan> loans = new HashMap<>();
     int today = 0;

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
            throw new ItemNotAvailableException(itemID + " cannot be borrowed");
        }
        if(((Borrowable)item).getStatus()){
            throw new ItemNotAvailableException(itemID + " is on loan");
        }
        if(member.getNumberOfBorrowedItems() == member.getMaxItems()){
            throw new BorrowLimitExceededException(memberID + " has reached the limit of " + member.getMaxItems());
        }
        loans.put(itemID, new Loan(item, member, today));
        ((Borrowable)item).setBorrowed();
        member.Borrowed();
        return loans.get(itemID).getDueDay();
    }

     public int returnItem(String itemID) throws LibraryException{
        if(!items.containsKey(itemID)){
            throw new ItemNotFoundException("item " + itemID + " not found");
        }
        LibraryItem item = items.get(itemID);
        if(!((Borrowable)item).getStatus()){
            throw new ItemNotOnLoanException(itemID + " is not on loan");
        }
        Loan loan = loans.get(itemID);
        int fine = loan.fine(today);
        loan.getMember().returned();
        ((Borrowable)loan.getItem()).returned();
        loans.remove(itemID);
        return fine;
    }

     public void advance(int days){
        today+=days;
    }

     public List<LibraryItem> search(String title){
        List<LibraryItem> result = new ArrayList<>();
        for(LibraryItem item : items.values()){
            if(item.getTitle().toLowerCase().contains(title.toLowerCase())){
                result.add(item);
            }
        }
        result.sort(Comparator.comparing(t -> t.getTitle()));
        return result;
    }

     public List<Loan> loansOf(String memberID) throws LibraryException{
        List<Loan> result = new ArrayList<>();
        if(!(members.containsKey(memberID))) throw new MemberNotFoundException("member " + memberID + " not found");
        for(Loan loan: loans.values()){
            if(loan.getMember().getID().equals(memberID)){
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
            if(l.getDueDay() < today){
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

     public void reserve(String memberID,String itemId) throws LibraryException{
        if(!members.containsKey(memberID)) throw new MemberNotFoundException("member " + memberID + " not found");
        Member member = members.get(memberID);
        if(!items.containsKey(itemId)) throw new ItemNotFoundException("item " + itemId + " not found");
        LibraryItem item = items.get(itemId);
        if(!(item instanceof Borrowable)) throw new ItemNotAvailableException(itemId + " cannot be borrowed");
        if(!((Borrowable)item).getStatus()) throw new ReservationNotAllowedException(itemId + " is available");
        if(loans.get(itemId).getMember() == member) throw new ReservationNotAllowedException(memberID + " already has " + itemId);
        if(((Borrowable)item).hasReserved(member)) throw new ReservationNotAllowedException(memberID + " already reserved " + itemId);
        ((Borrowable)item).reserve(member);
    }
}