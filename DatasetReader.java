package BOOK;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class DatasetReader {
   
    // responsible for reading the csv from archive folder and creating a list of Book objects
    public List<Book> readBooksFromCSV(String filePath) {
        List<Book> books = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] values = line.split(",");
                if (values.length == 7) {
                    String title = values[0].trim();
                    String author = values[1].trim();
                    String userRating = values[2].trim();
                    String numberOfReviews = values[3].trim();
                    String price = values[4].trim();
                    String yearOfBestSeller = values[5].trim();
                    String genre = values[6].trim();
                    Book book = new Book(title, author, userRating, numberOfReviews, price, yearOfBestSeller, genre);
                    books.add(book);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return books;
    }
}
