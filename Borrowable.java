interface Borrowable {
    int getFinePerDay();
    void reserve(Member member);
    Member getNext();
    boolean hasReserved(Member member);
    boolean getStatus();
    void setBorrowed();
    void returned();
}