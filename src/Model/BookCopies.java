package Model;
public class BookCopies {
    private int copyId;
    private Book book;
    private BookStockStatus status;
    public BookCopies(int copyId, Book book, BookStockStatus status) {
        this.copyId = copyId;
        this.book = book;
        this.status = status;
    }
    public BookCopies(Book book) {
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
