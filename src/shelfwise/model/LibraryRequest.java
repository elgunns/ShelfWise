package shelfwise.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

// Every member request (borrow, return, reservation, reading pack) extends this class.
public abstract class LibraryRequest {

    private final String id;
    private final String memberName;
    private final LocalDateTime createdAt;

    protected LibraryRequest(String id, String memberName) {
        this.id = id;
        this.memberName = memberName;
        this.createdAt = LocalDateTime.now();
    }

    public String getId() {
        return id;
    }

    public String getMemberName() {
        return memberName;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public abstract RequestType getType();

    // Copies that must be in stock before this request can be processed.
    // Key = book, value = how many copies.
    public abstract Map<Book, Integer> getRequiredCopies();

    // Copies that come back to the library.
    // Most requests return nothing, so the default is an empty map.
    public Map<Book, Integer> getReturnedCopies() {
        return new HashMap<>();
    }

    // Money that is added to the budget when the request succeeds.
    public abstract BigDecimal getFee();

    // One line for the save file, e.g. REQUEST;BORROW;R-0022;Nigar A.;978-0132350884
    public abstract String toSaveLine();

    // Short text about the request, e.g. "Clean Code"
    public abstract String describe();

    @Override
    public String toString() {
        return "#" + id + " " + getType() + " " + memberName + " " + describe();
    }
}
