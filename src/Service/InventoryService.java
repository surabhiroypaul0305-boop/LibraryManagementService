package Service;

import Model.Book;
import Model.BookCopies;
import Model.BookStockStatus;
import java.util.ArrayList;
import java.util.List;

public class InventoryService {
    private final BookService bookService;

    public InventoryService(BookService bookService) {
        this.bookService = bookService;
    }

    public List<BookCopies> getAvailableCopies(String isbn) {
        return bookService.getCopies(isbn).stream()
                .filter(c -> c.getStatus() == BookStockStatus.AVAILABLE)
                .toList();
    }

    public int getAvailableCount(String isbn) {
        return getAvailableCopies(isbn).size();
    }

    public List<BookCopies> getBorrowedCopies() {
        List<BookCopies> borrowed = new ArrayList<>();
        for (Book book : bookService.getAllBooks()) {
            for (BookCopies copy : bookService.getCopies(book.getIsbn())) {
                if (copy.getStatus() == BookStockStatus.BORROWED) {
                    borrowed.add(copy);
                }
            }
        }
        return borrowed;
    }
}
