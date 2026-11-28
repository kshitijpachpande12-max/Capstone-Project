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
