import java.util.List;

public interface BookService {
    int getTotalBooksByAuthor(String authorName);
    List<String> getAllAuthors();
    List<String> getBookNamesByAuthor(String authorName);
    List<Book> getBooksByRating(double rating);
    void printBooksAndPricesByAuthor(String authorName);
    List<Book> getAllBooks();
} 