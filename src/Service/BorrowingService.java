package Service;

import Model.BookCopies;
import Model.BookStockStatus;
import Model.LoanRecord;
import Model.Patron;
import exception.BookNotFoundException;

import java.time.LocalDate;

public class BorrowingService {
    private static final int MAX_BOOKS = 3;
    private static final int LOAN_DAYS = 14;

    private final BookService bookService;
    private final PatronService patronService;

    public BorrowingService(BookService bookService, PatronService patronService) {
        this.bookService = bookService;
        this.patronService = patronService;
    }

    public void checkout(String patronId, String isbn) {
        Patron patron = patronService.getPatron(patronId);

        if (patron.getActiveLoans().size() >= MAX_BOOKS) {
            System.out.println("Borrow limit reached for patron " + patronId);
            throw new RuntimeException("Borrow limit reached");
        }

        BookCopies copy = bookService.getCopies(isbn).stream()
                .filter(c -> c.getStatus() == BookStockStatus.AVAILABLE)
                .findFirst()
                .orElseThrow(() -> new BookNotFoundException("No copy available for " + isbn));

        copy.setStatus(BookStockStatus.BORROWED);

        LocalDate today = LocalDate.now();
        LoanRecord loan = new LoanRecord(copy.getBook(), copy, today, today.plusDays(LOAN_DAYS));
        patron.addLoan(loan);

        System.out.println("Checkout: patron=" + patronId + " isbn=" + isbn + " copyId=" + copy.getCopyId());
    }

    public void returnBook(String patronId, int copyId) {
        Patron patron = patronService.getPatron(patronId);

        LoanRecord loan = null;
        for (LoanRecord l : patron.getActiveLoans()) {
            if (l.getBookCopies().getCopyId() == copyId) {
                loan = l;
                break;
            }
        }
        if (loan == null) {
            throw new RuntimeException("No active loan for copyId " + copyId);
        }
        loan.markReturned();
        loan.getBookCopies().setStatus(BookStockStatus.AVAILABLE);

        if (loan.getReturnedDate().isAfter(loan.getDueDate())) {
            System.out.println("Late return: patron=" + patronId + " copyId=" + copyId);
        }
        System.out.println("Return: patron=" + patronId + " copyId=" + copyId);
    }
    public void printBorrowedBooks() {
        for (Patron patron : patronService.getAllPatrons()) {
            for (LoanRecord loan : patron.getActiveLoans()) {
                System.out.println(patron.getName() + " (id=" + patron.getId() + ") has borrowed '"
                        + loan.getBook().getTitle() + "' copyId=" + loan.getBookCopies().getCopyId()
                        + " due " + loan.getDueDate());
            }
        }
    }

}
