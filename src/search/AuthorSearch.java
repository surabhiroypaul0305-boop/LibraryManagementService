package search;

import Model.Book;
import java.util.Collection;
import java.util.List;

public class AuthorSearch implements SearchStrategy {
    @Override
    public List<Book> search(Collection<Book> books, String query) {
        return books.stream()
                .filter(b -> b.getAuthor().toLowerCase().contains(query.toLowerCase()))
                .toList();
    }
}
