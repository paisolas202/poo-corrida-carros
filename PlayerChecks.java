public class PlayerChecks {
    public static void main(String[] args) {
        // 1. Testar criação do jogador
        Player p = new Player("Matilde");
        if (!p.name.equals("Matilde") || p.position != 0) {
            throw new RuntimeException("Erro na criação do jogador");
        }
        System.out.println("PASS: Criação do jogador");

        // 2. Testar movimento normal
        p.mover(4);
        if (p.position != 4) {
            throw new RuntimeException("Erro no movimento normal");
        }
        System.out.println("PASS: Movimento normal");

        // 3. Testar limite da meta (casa 40)
        p.position = 38;
        p.mover(5); // 38 + 5 = 43, mas tem de ficar em 40
        if (p.position != 40) {
            throw new RuntimeException("Erro no limite da casa 40");
        }
        System.out.println("PASS: Limite da casa 40");

        // 4. Testar se o dado dá valores entre 1 e 6
        Dice dado = new Dice();
        for (int i = 0; i < 50; i++) {
            int valor = dado.roll();
            if (valor < 1 || valor > 6) {
                throw new RuntimeException("Erro: o dado deu um valor inválido (" + valor + ")");
            }
        }
        System.out.println("PASS: Dado entre 1 e 6");

        System.out.println("\nTodos os testes passaram com sucesso");
    }
}
