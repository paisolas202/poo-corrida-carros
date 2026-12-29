import java.util.List;

public class Main {
    public static void main(String[] args) {
        ConsoleView consola = new ConsoleView();
        Dice dado = new Dice();
        Board board = new Board();

        // 1. Criar jogadores com validação de nome
        String nome1 = consola.lerNomeJogador("Nome do Jogador 1: ");
        Player p1 = new Player(nome1);

        String nome2 = consola.lerNomeJogador("Nome do Jogador 2: ");
        Player p2 = new Player(nome2);

        consola.mostrarMensagem("\n--- ESTADO INICIAL DA CORRIDA ---");
        consola.mostrarMensagem(p1.name + " esta na casa: " + p1.position);
        consola.mostrarMensagem(p2.name + " esta na casa: " + p2.position);

        // 2. Qualificação / Pole position (com desempate)
        consola.mostrarMensagem("\n--- QUALIFICACAO (POLE POSITION) ---");
        int pole1;
        int pole2;

        do {
            consola.esperarEnter(p1.name + ", carrega no Enter para a pole position...");
            pole1 = dado.roll();
            consola.mostrarMensagem(p1.name + " fez " + pole1);

            consola.esperarEnter(p2.name + ", carrega no Enter para a pole position...");
            pole2 = dado.roll();
            consola.mostrarMensagem(p2.name + " fez " + pole2);

            if (pole1 == pole2) {
                consola.mostrarMensagem("Empate! Vamos repetir a pole position.");
            }
        } while (pole1 == pole2);

        List<Player> ordemCorrida = (pole2 > pole1) ? List.of(p2, p1) : List.of(p1, p2);
        consola.mostrarMensagem("Arranca em 1.o lugar: " + ordemCorrida.get(0).name + "!");

        // 3. Ciclo principal da corrida
        consola.mostrarMensagem("\n--- INICIO DA CORRIDA ---");
        int turno = 0;
        boolean haVencedor = false;

        while (!haVencedor) {
            Player atual = ordemCorrida.get(turno % ordemCorrida.size());

            // Se o jogador tiver de saltar a jogada, o Board trata da mensagem e limpa a flag
            if (atual.saltarJogada) {
                board.moverJogador(atual, 0, ordemCorrida);
            } else {
                consola.esperarEnter("\nVez de " + atual.name + " (carrega no Enter para lancar o dado)...");
                int valorDado = dado.roll();
                consola.mostrarMensagem(atual.name + " tirou " + valorDado + " no dado.");

                haVencedor = board.moverJogador(atual, valorDado, ordemCorrida);

                if (haVencedor) {
                    consola.mostrarMensagem("\nVITORIA! " + atual.name + " chegou a meta (casa " + atual.position + ")!");
                }
            }

            turno++;
        }

        consola.fechar();
    }
}
