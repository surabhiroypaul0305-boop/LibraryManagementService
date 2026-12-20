package search;

import Model.Book;
import java.util.Collection;
import java.util.List;

public class TitleSearch implements SearchStrategy {
    @Override
    public List<Book> search(Collection<Book> books, String query) {
        return books.stream()
                .filter(b -> b.getTitle().toLowerCase().contains(query.toLowerCase()))
                .toList();
    }
}
