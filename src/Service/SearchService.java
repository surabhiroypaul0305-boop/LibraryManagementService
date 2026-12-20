package Service;

import Model.Book;
import search.SearchStrategy;
import java.util.List;

public class SearchService {
    private final BookService bookService;

    public SearchService(BookService bookService) {
        this.bookService = bookService;
    }

    public List<Book> search(SearchStrategy strategy, String query) {
        return strategy.search(bookService.getAllBooks(), query);
    }
}
