import Model.Book;
import Service.*;
import search.AuthorSearch;
import search.IsbnSearch;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        BookService bookService = new BookService();
        PatronService patronService = new PatronService();
        BorrowingService borrowingService = new BorrowingService(bookService, patronService);

        patronService.addPatron("Sam", "sam@mail.com", "9999999999");
        bookService.addBook(new Book("111", 2020, "Java Basics", "Alice"), 2);
        patronService.addPatron("Riya", "riya@mail.com", "9998999999");
        bookService.addBook(new Book("112", 2020, "Adv Java", "Alice1"), 2);

        patronService.addPatron("tina", "tina@mail.com", "0999999999");
        bookService.addBook(new Book("113", 2020, "Python", "Alice2"), 2);

        borrowingService.checkout("101", "111");
        SearchService searchService = new SearchService(bookService);
        InventoryService inventoryService = new InventoryService(bookService);
        bookService.getAllBooks();
        borrowingService.printBorrowedBooks();
        System.out.println(searchService.search(new AuthorSearch(), "alice"));
        System.out.println(searchService.search(new IsbnSearch(), "111"));

        System.out.println("Available: " + inventoryService.getAvailableCount("111"));
        borrowingService.checkout("101", "111");
        System.out.println("Available: " + inventoryService.getAvailableCount("111"));
        System.out.println("Borrowed copies: " + inventoryService.getBorrowedCopies().size());

    }
}