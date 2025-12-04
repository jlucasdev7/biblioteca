import java.util.Objects;

public class Livro {
    private String titleBook;
    private String authorBook;
    private int yearPublicationBook;
    private int id;
    private boolean isAvailable;

    // Constructor:


    public Livro(int id, String titleBook, String authorBook, int yearPublicationBook) {
        this.titleBook = titleBook;
        this.authorBook = authorBook;
        this.yearPublicationBook = yearPublicationBook;
        this.id = id;
        isAvailable = true;
    }

    // Getters e Setters:

    public String getTitleBook() { return titleBook;}

    public void setTitleBook(String titleBook) { this.titleBook = titleBook;}

    public  String getAuthorBook(String authorBook) { return authorBook;}

    public void setAuthorBook(String authorBook) { this.authorBook = authorBook;}

    public int getYearPublicationBook() { return yearPublicationBook;}

    public void setYearPublicationBook(int yearPublicationBook) { this.yearPublicationBook = yearPublicationBook;}

    public int getId() { return  id;}

    public boolean isAvailable() {return isAvailable;}

    public void notAvailable(boolean isAvailable) {
        if (!(isAvailable)) {
            this.isAvailable = false;
        } else {
            this.isAvailable = true;
        }
    }

    // Overrides:

    @Override
    public String toString() {
        return "ID: " + id +
                " | Nome do Livro: " + titleBook +
                " | Autor do Livro: " + authorBook +
                " | Ano de Publicação: " + yearPublicationBook +
                " | Disponibilidade: " + isAvailable;
    }

    @Override
    public boolean equals(Object o) {
        if(!(o instanceof  Livro livros)) return false;
        return Objects.equals(id, livros.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}


