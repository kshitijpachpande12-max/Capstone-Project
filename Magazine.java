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