import java.io.*;
import java.util.*;

public class DatasetReader {
    
    public List<Book> readDataset(String filename) {
        List<Book> books = new ArrayList<>();
        
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            br.readLine();
            
            while ((line = br.readLine()) != null) {
                Book book = parseBookFromLine(line);
                if (book != null) {
                    books.add(book);
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
        
        return books;
    }
    
    private Book parseBookFromLine(String line) {
        String[] parts = line.split(",");
        if (parts.length >= 7) {
            try {
                String title = parts[0].trim();
                String author = parts[1].trim();
                double userRating = Double.parseDouble(parts[2].trim());
                int reviews = Integer.parseInt(parts[3].trim());
                double price = Double.parseDouble(parts[4].trim());
                int year = Integer.parseInt(parts[5].trim());
                String genre = parts[6].trim();
                
                return new Book(title, author, userRating, reviews, price, year, genre);
            } catch (NumberFormatException e) {
                return null;
            }
        }
        return null;
    }
} 