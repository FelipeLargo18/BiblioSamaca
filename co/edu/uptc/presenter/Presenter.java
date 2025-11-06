package co.edu.uptc.presenter;

import co.edu.uptc.model.Book;
import co.edu.uptc.model.CommunityBook;
import co.edu.uptc.view.IOManager;
import java.util.ArrayList;

public class Presenter {

    private IOManager io;
    private ArrayList<Book> books;

    public Presenter() {
        io = new IOManager();
        books = new ArrayList<>();
    }

    private void addCentralBook() {
        String title = io.readData("Ingrese el titulo del libro:");
        String author = io.readData("Ingrese el autor del libro:");
        books.add(new Book(title, author));
        io.showMessage("Libro agregado a la coleccion central");
    }

    private void addCommunityBook() {
        String title = io.readData("Ingrese el titulo del libro:");
        String author = io.readData("Ingrese el autor del libro:");
        String owner = io.readData("Ingrese el nombre del propietario:");
        books.add(new CommunityBook(title, author, owner));
        io.showMessage("Libro comunitario agregado con exito");
    }

    private void showBooks() {
        if (books.isEmpty()) {
            io.showMessage("No hay libros registrados");
            return;
        }
        String list = "";
        for (Book b : books) {
            list += b.show() + "\n";
        }
        io.showMessage(list);
    }

    private void borrowBook() {
        String title = io.readData("Ingrese el titulo del libro a prestar:");
        for (Book b : books) {
            if (b.getTitle().equalsIgnoreCase(title)) {
                try {
                    b.borrowBook();
                    io.showMessage("Libro prestado con exito");
                } catch (Exception e) {
                    io.showMessage(e.getMessage());
                }
                return;
            }
        }
        io.showMessage("Libro no encontrado");
    }

    private void returnBook() {
        String title = io.readData("Ingrese el titulo del libro a devolver:");
        for (Book b : books) {
            if (b.getTitle().equalsIgnoreCase(title)) {
                b.returnBook();
                io.showMessage("Libro devuelto con exito");
                return;
            }
        }
        io.showMessage("Libro no encontrado");
    }

    // === Metodo init ubicado al final de la clase ===
    public void init() {
        int option;
        do {
            option = io.showMenu();
            switch (option) {
                case 1: addCentralBook(); break;
                case 2: addCommunityBook(); break;
                case 3: showBooks(); break;
                case 4: borrowBook(); break;
                case 5: returnBook(); break;
                case 6: io.showMessage("Saliendo del sistema..."); break;
                default: io.showMessage("Opcion no valida");
            }
        } while (option != 6);
    }
}
