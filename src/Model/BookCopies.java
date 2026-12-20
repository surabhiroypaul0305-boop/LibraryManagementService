package Model;

import util.IdGenerator;

public class BookCopies {
    private int copyId;
    private Book book;
    private BookStockStatus status;
    public BookCopies( Book book) {
        this.copyId = IdGenerator.getInstance().generateId();
        this.book = book;
        this.status = BookStockStatus.AVAILABLE;
    }

    public Book getBook() {
        return book;
    }
    public BookStockStatus getStatus() {
        return status;
    }
    public void setStatus(BookStockStatus status) {
        this.status = status;
    }

    public int getCopyId() {
        return copyId;
    }
}
