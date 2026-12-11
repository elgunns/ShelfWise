package shelfwise.model;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

public class BorrowRequest extends LibraryRequest {

    private static final BigDecimal FEE = new BigDecimal("2.00");

    private final Book book;

    public BorrowRequest(String id, String memberName, Book book) {
        super(id, memberName);
        this.book = book;
    }

    public Book getBook() {
        return book;
    }

    public RequestType getType() {
        return RequestType.BORROW;
    }

    public Map<Book, Integer> getRequiredCopies() {
        Map<Book, Integer> needed = new HashMap<>();
        needed.put(book, 1);
        return needed;
    }

    public BigDecimal getFee() {
        return FEE;
    }

    public String toSaveLine() {
        return "REQUEST;BORROW;" + getId() + ";" + getMemberName() + ";" + book.isbn();
    }

    public String describe() {
        return "\"" + book.title() + "\"";
    }
}
