import java.util.*;

public class Driver {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Amazon Bestselling Books Dataset Analyzer");
        System.out.println("=======================================");
        
        System.out.print("Enter the CSV filename (e.g., bestsellers with categories.csv): ");
        String filename = scanner.nextLine();
        
        DatasetReader dataReader = new DatasetReader();
        List<Book> books = dataReader.readDataset(filename);
        
        BookService bookService = new BookServiceImpl(books);
        
        while (true) {
            System.out.println("\nChoose an option:");
            System.out.println("1. Total number of books by an author");
            System.out.println("2. All authors in the dataset");
            System.out.println("3. Names of all books by an author");
            System.out.println("4. Books with a specific user rating");
            System.out.println("5. Names and prices of books by an author");
            System.out.println("6. Print all book details");
            System.out.println("7. Exit");
            System.out.print("Enter your choice (1-7): ");
            
            int choice = scanner.nextInt();
            scanner.nextLine();
            
            switch (choice) {
                case 1:
                    System.out.print("Enter author name: ");
                    String author1 = scanner.nextLine();
                    int count = bookService.getTotalBooksByAuthor(author1);
                    System.out.println("Total books by " + author1 + ": " + count);
                    break;
                    
                case 2:
                    List<String> authors = bookService.getAllAuthors();
                    System.out.println("All authors in the dataset:");
                    authors.forEach(author -> System.out.println("- " + author));
                    break;
                    
                case 3:
                    System.out.print("Enter author name: ");
                    String author2 = scanner.nextLine();
                    List<String> bookNames = bookService.getBookNamesByAuthor(author2);
                    if (bookNames.isEmpty()) {
                        System.out.println("No books found for author: " + author2);
                    } else {
                        System.out.println("Books by " + author2 + ":");
                        bookNames.forEach(bookName -> System.out.println("- " + bookName));
                    }
                    break;
                    
                case 4:
                    System.out.print("Enter user rating (e.g., 4.7): ");
                    double rating = scanner.nextDouble();
                    List<Book> booksWithRating = bookService.getBooksByRating(rating);
                    if (booksWithRating.isEmpty()) {
                        System.out.println("No books found with rating: " + rating);
                    } else {
                        System.out.println("Books with rating " + rating + ":");
                        booksWithRating.forEach(book -> 
                            System.out.println("- " + book.getTitle() + " by " + book.getAuthor())
                        );
                    }
                    break;
                    
                case 5:
                    System.out.print("Enter author name: ");
                    String author3 = scanner.nextLine();
                    bookService.printBooksAndPricesByAuthor(author3);
                    break;
                    
                case 6:
                    List<Book> allBooks = bookService.getAllBooks();
                    System.out.println("All books in the dataset:");
                    allBooks.forEach(Book::printDetails);
                    break;
                    
                case 7:
                    System.out.println("Goodbye!");
                    scanner.close();
                    System.exit(0);
                    break;
                    
                default:
                    System.out.println("Invalid choice. Please enter 1-7.");
            }
        }
    }
} 