package shelfwise.model;

import java.math.BigDecimal;

public record Book(String isbn, String title, String author, Genre genre, BigDecimal price) {

    // Two books are the same book if they have the same ISBN.
    // We need this because Book will be used as a key in a HashMap.
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Book other = (Book) o;
        return isbn.equals(other.isbn);
    }

    @Override
    public int hashCode() {
        return isbn.hashCode();
    }
}
