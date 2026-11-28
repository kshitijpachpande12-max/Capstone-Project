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