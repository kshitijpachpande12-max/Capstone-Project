import java.util.*;

abstract class LibraryItem {
    String ID;
    String title;

    protected LibraryItem(String id, String title) {
        this.ID = id;
        this.title = title;
    }

    public String getID() {
        return ID;
    }

    public String getTitle() {
        return title;
    }

    abstract public String getType();
}
