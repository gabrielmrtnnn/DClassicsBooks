package com.example.dclassicsbooks;

public class Book {
    int image, detailImage;
    String title, author, price, genre, description, authorDescription;

    public Book(int image, int detailImage, String title, String author, String price, String genre,
                String description, String authorDescription) {
        this.image = image;
        this.detailImage = detailImage;
        this.title = title;
        this.author = author;
        this.price = price;
        this.genre = genre;
        this.description = description;
        this.authorDescription = authorDescription;
    }

    public int getImage() {
        return image;
    }

    public int getDetailImage() {
        return detailImage;
    }


    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getPrice() {
        return price;
    }


    public String getGenre() {
        return genre;
    }

    public String getDescription() {
        return description;
    }

    public String getAuthorDescription() {
        return authorDescription;
    }
}