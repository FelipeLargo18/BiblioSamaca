package co.edu.uptc.model;

public class CommunityBook extends Book {
    private String owner;

    public CommunityBook(String title, String author, String owner) {
        super(title, author);
        this.owner = owner;
    }

    @Override
    public String show() {
        return super.show() + " | Propietario: " + owner;
    }
}
