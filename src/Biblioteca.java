import java.util.ArrayList;
import java.util.List;

public class Biblioteca {
    private List<Livro> livros;
    private int addId;

    // Constructor:

    public Biblioteca() {
        this.livros =  new ArrayList<>();
        this.addId = 1;
    }

    // Métodos:

    // Add Livro:

    public void addBook(String title, String autor, int yearPublication) {
        Livro novolivro = new Livro(addId, title, autor, yearPublication);
        livros.add(novolivro);
        addId++;
        System.out.println("\nLivro " + novolivro.getTitleBook() + " foi adicionada.");
    }

    // Editar Livro

    public boolean editBook(int id, String newTitle, String newAutor, int newYearPublication) {
        for (Livro livro : livros) {
            if(livro.getId() == id && livro.isAvailable()) {
                livro.setTitleBook(newTitle);
                livro.setAuthorBook(newAutor);
                livro.setYearPublicationBook(newYearPublication);
                System.out.println("\nLivro " + livro.getTitleBook() + " foi editado.");
                return true;
            }
        }
        System.out.println("\nId " + " inexistente ou indisponível no momento.");
        return false;
    }

    // Empréstimo de Livro:

    public boolean loanBook (String titleBook) {
        for (Livro livro : livros) {
            if(livro.getTitleBook() == titleBook && livro.isAvailable()) {
                System.out.println("\nLivro " + livro.getTitleBook() + "  foi emprestado.");
                livro.notAvailable(false);
                return true;
            }
        }
        System.out.println("\nLivro " + titleBook + " não foi emprestado ou título errado.");
        return false;
    }

    // Devolução de Livro:

    public boolean returnBook(String titleBook) {
        for (Livro livro : livros) {
            if (livro.getTitleBook() == titleBook && !(livro.isAvailable())) {
                System.out.println("\nLivro " + livro.getTitleBook() + " foi devolvido.");
                livro.notAvailable(true);
                return true;
            }
        }
        System.out.println("\nLivro " + titleBook + " ainda disponível, inexistente ou título errado.");
        return false;
    }

    // Lista de Livros Parecidos com Pesquisa de Título de Livro:

    public void listLoanBook (String buscarLivro) {
        boolean haveBook = false;
        for (Livro livro : livros) {
            if(livro.getTitleBook().contains(buscarLivro)) {
                System.out.println("Id: " + livro.getId() + " | Livro " + livro.getTitleBook() + ".");
                haveBook = true;
            }
        }
        if (!(haveBook)) {
            System.out.println("Nenhum livro encontrado com o termo: " + buscarLivro);
        }
    }

    // Listando Livros Apenas Disponíveis:

    public void listAvailablesBooks() {
        for(Livro livro : livros) {
            if(livro.isAvailable()) {
                System.out.println(livro.toString());
            }
        }
    }

    // Listando Livros que Foram Adicionados em Ordem:

    public void listBooks() {
        for(Livro livro : livros) {
            System.out.println(livro.toString());
        }
    }
}
