import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        Usuario usuario = new Usuario("admin", "123");
        Carrinho carrinho = new Carrinho();

        ArrayList<Produto> cardapio = new ArrayList<>();
        cardapio.add(new Produto("Cachorro-Quente", 10));
        cardapio.add(new Produto("Sushi", 30));
        cardapio.add(new Produto("Pizza", 25));
        cardapio.add(new Produto("Baguncinha", 15));

        // LOGIN
        while (true) {
            System.out.println("1 - Login");
            System.out.println("0 - Sair");
            int op = sc.nextInt();
            sc.nextLine();

            if (op == 0) {
                System.out.println("Encerrando...");
                return;
            }

            System.out.print("Usuário: ");
            String user = sc.nextLine();

            System.out.print("Senha: ");
            String pass = sc.nextLine();

            if (usuario.autenticar(user, pass)) {
                System.out.println("Login realizado!");
                break;
            } else {
                System.out.println("Credenciais inválidas!");
            }
        }

        // MENU PRINCIPAL
        while (true) {
            System.out.println("\n--- MENU ---");
            System.out.println("1 - Ver Cardápio");
            System.out.println("2 - Incluir Item");
            System.out.println("3 - Consultar Carrinho");
            System.out.println("4 - Editar Item");
            System.out.println("5 - Excluir Item");
            System.out.println("0 - Sair");

            int op = sc.nextInt();

            switch (op) {
                case 1:
                    mostrarCardapio(cardapio);
                    break;

                case 2:
                    mostrarCardapio(cardapio);
                    System.out.print("Escolha o item: ");
                    int escolha = sc.nextInt();
                    carrinho.adicionar(cardapio.get(escolha));
                    break;

                case 3:
                    carrinho.listar();
                    break;

                case 4:
                    carrinho.listar();
                    System.out.print("Qual índice editar: ");
                    int edit = sc.nextInt();
                    mostrarCardapio(cardapio);
                    System.out.print("Novo item: ");
                    int novo = sc.nextInt();
                    carrinho.editar(edit, cardapio.get(novo));
                    break;

                case 5:
                    carrinho.listar();
                    System.out.print("Qual índice remover: ");
                    int rem = sc.nextInt();
                    carrinho.remover(rem);
                    break;

                case 0:
                    System.out.println("Saindo...");
                    return;

                default:
                    System.out.println("Opção inválida.");
            }
        }
    }

    public static void mostrarCardapio(ArrayList<Produto> cardapio) {
        for (int i = 0; i < cardapio.size(); i++) {
            System.out.println(i + " - " + cardapio.get(i));
        }
    }
}