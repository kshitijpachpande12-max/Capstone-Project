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