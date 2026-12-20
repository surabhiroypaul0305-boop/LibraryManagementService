package Model;
import java.time.LocalDate;
public class LoanRecord {
    private BookStockStatus bookStockStatus;
    private LocalDate borrowDate;
    private LocalDate dueDate;
    private LocalDate returnedDate;
    private Book book;
    private BookCopies bookCopies;

    public LoanRecord(Book book, BookCopies copy, LocalDate today, LocalDate localDate) {
    }

    public boolean isActive() {
        return returnedDate == null;      // true = still borrowed
    }
    public void markReturned() {
        this.returnedDate = LocalDate.now();
    }

    public LoanRecord(LocalDate borrowDate, LocalDate dueDate, LocalDate returnedDate,Book book, BookCopies bookCopies) {
        this.borrowDate = borrowDate;
        this.dueDate = dueDate;
        this.returnedDate = returnedDate;
        this.book = book;
        this.bookCopies = bookCopies;
    }
    public BookStockStatus getBookStockStatus() {
        return bookStockStatus;
    }
    public LocalDate getBorrowDate() {
        return borrowDate;
    }
    public LocalDate getDueDate() {
        return dueDate;
    }
    public LocalDate getReturnedDate() {
        return returnedDate;
    }
    public Book getBook() {
        return book;
    }
    public BookCopies getBookCopies() {
        return bookCopies;
    }
}
