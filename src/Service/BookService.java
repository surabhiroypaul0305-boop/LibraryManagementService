package Service;

import Model.Book;
import Model.BookCopies;
import Model.BookStockStatus;
import exception.BookNotFoundException;

import java.util.*;

public class BookService {
    private final Map<String, Book> books = new HashMap<>();             // isbn -> Book
    private final Map<String, List<BookCopies>> copies = new HashMap<>();

    public void addBook(Book book , int numberOfCopies){if (numberOfCopies <= 0) {
        throw new BookNotFoundException("Number of copies must be at least 1");
    }
        String isbn = book.getIsbn();

        // store the book only if the ISBN is new
        books.putIfAbsent(isbn, book);

        // get this ISBN's copy list, creating it if needed
        List<BookCopies> list = copies.computeIfAbsent(isbn, k -> new ArrayList<>());

        // use the stored Book so all copies share one object
        Book stored = books.get(isbn);
        for (int i = 0; i < numberOfCopies; i++) {
            list.add(new BookCopies(stored));
        }
        System.out.println("Added " + numberOfCopies + " copies of '" + stored.getTitle() + "' (isbn=" + isbn + ")");

    }
    public void removeBook(String isbn){
        getBook(isbn);   // throws if the ISBN is unknown

        boolean anyBorrowed = copies.get(isbn).stream()
                .anyMatch(c -> c.getStatus() == BookStockStatus.BORROWED);
        if (anyBorrowed) {
            System.out.println("Cannot remove isbn=" + isbn + ": a copy is borrowed");
            throw new BookNotFoundException("Cannot remove book: a copy is currently borrowed");
        }

        books.remove(isbn);
        copies.remove(isbn);
        System.out.println("Removed book isbn=" + isbn);
    }
    public Book getBook(String isbn){
        Book book = books.get(isbn);
        if (book == null) {
            throw new BookNotFoundException("Book not found: " + isbn);
        }
        return book;
    }
    public Collection<Book> getAllBooks() {
        return Collections.unmodifiableCollection(books.values());
    }

    public List<BookCopies> getCopies(String isbn) {
        getBook(isbn);   // throws if the ISBN is unknown
        return Collections.unmodifiableList(copies.get(isbn));
    }
    public void updateBook(String isbn, String title, String author, int year) {
        Book book = getBook(isbn);   // throws if missing
        book.setTitle(title);
        book.setAuthor(author);
        book.setPublicationYear(year);
        System.out.println("Updated book isbn=" + isbn);
    }

}
