package BOOK;

public class Book {
    private String title;
    private String author;
    private String userRating;
    private String numberOfReviews;
    private String price;
    private String yearOfBestSeller;
    private String genre;

    public Book(String title, String author, String userRating, String numberOfReviews, String price, String yearOfBestSeller, String genre) {
        this.title = title;
        this.author = author;
        this.userRating = userRating;
        this.numberOfReviews = numberOfReviews;
        this.price = price;
        this.yearOfBestSeller = yearOfBestSeller;
        this.genre = genre;
    }

    public String getTitle() {
        return title;
    }
    public String getAuthor() {
        return author;
    }
    public String getUserRating() {
        return userRating;
    }
    public String getNumberOfReviews() {
        return numberOfReviews;
    }
    public String getPrice() {
        return price;
    }
    public String getYearOfBestSeller() {
        return yearOfBestSeller;
    }
    public String getGenre() {
        return genre;
    }

    public void setTitle(String title) {
        this.title = title;
    }
    public void setAuthor(String author) {
        this.author = author;
    }
    public void setUserRating(String userRating) {
        this.userRating = userRating;
    }
    public void setNumberOfReviews(String numberOfReviews) {
        this.numberOfReviews = numberOfReviews;
    }
    public void setPrice(String price) {
        this.price = price;
    }
    public void setYearOfBestSeller(String yearOfBestSeller) {
        this.yearOfBestSeller = yearOfBestSeller;
    }
    public void setGenre(String genre) {
        this.genre = genre;
    }

    public String printDetails(){
        return "Title: " + title + "\nAuthor: " + author + "\nUser Rating: " + userRating + "\nNumber of Reviews: " + numberOfReviews +
                "\nPrice: " + price + "\nYear of Best Seller: " + yearOfBestSeller + "\nGenre: " + genre;
    }



}
