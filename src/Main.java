public class Main {
    public static void main(String[] args) {
        Biblioteca livro = new Biblioteca();

        //Add Book:

        livro.addBook("A Arte de Viver","Epiteto",2023);
        livro.addBook("Sobrevidade da Vida","Senêca",2023);
        livro.addBook("Meditações","Marcos Aurélio",2021);
        livro.addBook("365 Reflexões Estoicas","Luke",2020);

        // Edite Book:

        livro.editBook(2,"Sobrevidade da Vida","Senêca",2020);

        // Empréstimo Book:

        livro.loanBook("A Arte de Viver");
        livro.loanBook("Sobrevidade da Vida");

        // Devolução Book:

        livro.returnBook("A Arte de Viver");
        livro.returnBook("Meditações");

        // Livros Parecidos com o Algoritmo de Busca:

        System.out.println("\nLista Completa do Livros Encontrados Através do Algoritmo de Busca:\n");

        livro.listLoanBook("Vi");

        // Lista dos Livros Apenas Disponìveis:

        System.out.println("\nLista Completa dos Livros Disponíveis:\n");

        livro.listAvailablesBooks();

        // Lista dos Livros Total:

        System.out.println("\nLista Total dos Livros:\n");

        livro.listBooks();
    }
}
