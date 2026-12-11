package shelfwise.model;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

// A member borrows one copy of a book.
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

    @Override
    public RequestType getType() {
        return RequestType.BORROW;
    }

    @Override
    public Map<Book, Integer> getRequiredCopies() {
        Map<Book, Integer> needed = new HashMap<>();
        needed.put(book, 1);
        return needed;
    }

    @Override
    public BigDecimal getFee() {
        return FEE;
    }

    @Override
    public String toSaveLine() {
        return "REQUEST;BORROW;" + getId() + ";" + getMemberName() + ";" + book.isbn();
    }

    @Override
    public String describe() {
        return "\"" + book.title() + "\"";
    }
}
