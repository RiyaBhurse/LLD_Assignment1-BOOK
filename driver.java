package BOOK;

import java.util.HashSet;
import java.util.List;

public class driver {
    private static String filePath = "/home/riya/Desktop/ICP/LLD/BOOK/archive/bestsellers with categories.csv"; // Path to the CSV file
    DatasetReader datasetReader = new DatasetReader();
    List<Book> books = datasetReader.readBooksFromCSV(filePath);

    public int totalNumberOfBooksByAuthor(String authorName) {
        int count = 0;
        for (Book book : books) {
            if (book.getAuthor().equalsIgnoreCase(authorName)) {
                count++;
            }
        }
        return count;  
    }

    public void printAllTheBooksByAuthor(String authorName) {
        for (Book book : books) {
            if (book.getAuthor().equalsIgnoreCase(authorName)) {
                System.out.println("Title: " + book.getTitle());
            }
        }
    }

    public void printAllTheAuthors() {
        HashSet<String> authors = new HashSet<>();
        for (Book book : books) {
            authors.add(book.getAuthor());
        }
        for (String author : authors) {
            System.out.println(author);
        }
    }

    public void printAllTheBooksWithUserRatingOf(String userRating) {
        for (Book book : books) {
            if (book.getUserRating().equalsIgnoreCase(userRating)) {
                System.out.println("Title: " + book.getTitle() + ", Author: " + book.getAuthor());
            }
        }
    }

    public void printPriceOfAllTheBooksByAuthor(String authorName) {
        for (Book book : books) {
            if (book.getAuthor().equalsIgnoreCase(authorName)) {
                System.out.println("Title: " + book.getTitle() + ", Price: " + book.getPrice());
            }
        }
    }
    public static void main(String[] args) {
        DatasetReader datasetReader = new DatasetReader();
        List<Book> books = datasetReader.readBooksFromCSV(filePath);
        
        for (Book book : books) {
            System.out.println("Title: " + book.getTitle() + ", Author: " + book.getAuthor() +
                               ", User Rating: " + book.getUserRating() + ", Number of Reviews: " + book.getNumberOfReviews() +
                               ", Price: " + book.getPrice() + ", Year of Best Seller: " + book.getYearOfBestSeller() +
                               ", Genre: " + book.getGenre());
        }
    }
}
