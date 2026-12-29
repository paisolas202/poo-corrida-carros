import java.util.Scanner;

public class ConsoleView {
    private Scanner scanner;

    public ConsoleView() {
        this.scanner = new Scanner(System.in);
    }
    public void mostrarMensagem(String mensagem) {
        System.out.println(mensagem);
    }

    //le o nome do jogador e garante que nao fica vazio (com tratamento de excecoes)
    public String lerNomeJogador(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String nome = scanner.nextLine().trim();

                if (nome.isEmpty()) {
                    throw new IllegalArgumentException("O nome não pode estar vazio");
                }
                return nome;
            } catch (Exception e) {
                System.out.println("Erro: " + e.getMessage() + " Tenta novamente.");
            }
        }
    }

    //pausa o jogo até o utilizador carregar no enter para lançar o dado
    public void esperarEnter(String mensagem) {
        System.out.print(mensagem);
        scanner.nextLine();
    }

    public void fechar() {
        scanner.close();
    }
}
