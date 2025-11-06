package co.edu.uptc.model;

public class Book {
    private String title;
    private String author;
    private boolean available;

    public Book(String title, String author) {
        this.title = title;
        this.author = author;
        this.available = true;
    }

    public void borrowBook() throws Exception {
        if (!available) {
            throw new Exception("El libro no esta disponible");
        }
        available = false;
    }

    public void returnBook() {
        available = true;
    }

    public String show() {
        return "Titulo: " + title + " | Autor: " + author + " | Disponible: " + available;
    }

    public boolean isAvailable() {
        return available;
    }

    public String getTitle() {
        return title;
    }
}
