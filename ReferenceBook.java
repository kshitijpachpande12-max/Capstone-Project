class ReferenceBook extends LibraryItem {
    String author;

    ReferenceBook(String ID, String title, String author) {
        super(ID, title);
        this.author = author;
    }

    public String getType() {
        return "REFERENCE";
    }
}
