package shelfwise.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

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

   
    public abstract Map<Book, Integer> getRequiredCopies();

    public Map<Book, Integer> getReturnedCopies() {
        return new HashMap<>();
    }

    public abstract BigDecimal getFee();

    public abstract String toSaveLine();

   
    public abstract String describe();

    public String toString() {
        return "#" + id + " " + getType() + " " + memberName + " " + describe();
    }
}
