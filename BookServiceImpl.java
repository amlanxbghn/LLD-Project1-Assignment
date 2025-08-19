import java.util.*;
import java.util.stream.Collectors;

public class BookServiceImpl implements BookService {
    private List<Book> books;
    
    public BookServiceImpl(List<Book> books) {
        this.books = new ArrayList<>(books);
    }
    
    @Override
    public int getTotalBooksByAuthor(String authorName) {
        return (int) books.stream()
                .filter(book -> book.getAuthor().equalsIgnoreCase(authorName))
                .count();
    }
    
    @Override
    public List<String> getAllAuthors() {
        return books.stream()
                .map(Book::getAuthor)
                .distinct()
                .collect(Collectors.toList());
    }
    
    @Override
    public List<String> getBookNamesByAuthor(String authorName) {
        return books.stream()
                .filter(book -> book.getAuthor().equalsIgnoreCase(authorName))
                .map(Book::getTitle)
                .collect(Collectors.toList());
    }
    
    @Override
    public List<Book> getBooksByRating(double rating) {
        return books.stream()
                .filter(book -> book.getUserRating() == rating)
                .collect(Collectors.toList());
    }
    
    @Override
    public void printBooksAndPricesByAuthor(String authorName) {
        System.out.println("Books and prices by " + authorName + ":");
        List<Book> authorBooks = books.stream()
                .filter(book -> book.getAuthor().equalsIgnoreCase(authorName))
                .collect(Collectors.toList());
        
        if (authorBooks.isEmpty()) {
            System.out.println("No books found for author: " + authorName);
        } else {
            authorBooks.forEach(book -> 
                System.out.println(book.getTitle() + " - $" + book.getPrice())
            );
        }
    }
    
    @Override
    public List<Book> getAllBooks() {
        return new ArrayList<>(books);
    }
} 