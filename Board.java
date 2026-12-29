import java.util.ArrayList;
import java.util.List;

// Classe que representa o tabuleiro do jogo.
// A pista é uma lista de 41 casas (0 a 40), onde cada casa é um objeto
// que implementa a interface Casa (CasaNormal, CasaDRS, CasaPneusGastos, ...).
public class Board {

    // Lista que guarda todas as casas da pista (índice 0 a 40)
    private final List<Casa> pista;

    // Construtor: cria a pista com casas normais e depois substitui
    // as posições especiais pelas casas correspondentes.
    public Board() {
        pista = new ArrayList<>();

        // 1. Preencher toda a pista (0 a 40) com casas normais
        //    (as casas não tem efeito especial)
        for (int i = 0; i <= 40; i++) {
            pista.add(new CasaNormal());
        }

        // 2. Substituir pelas casas especiais
        //    Pneus gastos: casas 6, 17 e 29
        pista.set(6, new CasaPneusGastos());
        pista.set(17, new CasaPneusGastos());
        pista.set(29, new CasaPneusGastos());

        //    DRS: casas 10, 23 e 34
        pista.set(10, new CasaDRS());
        pista.set(23, new CasaDRS());
        pista.set(34, new CasaDRS());

        //    Safety Car: casa 14
        pista.set(14, new CasaSafetyCar());

        //    Ultrapassagem: casa 20
        pista.set(20, new CasaUltrapassagem());

        //    Bandeira vermelha: casa 31
        pista.set(31, new CasaBandeiraVermelha());

        //    Sprint final: casa 37
        pista.set(37, new CasaSprintFinal());
    }

    // Metodo principal que o jogo vai chamar para mover o jogador.
    // Recebe:
    //   - jogador: o jogador que vai jogar no seu turno
    //   - passosDado: o valor tirado no dado (1 a 6)
    //   - todosJogadores: lista com todos os jogadores (necessária para o Safety Car)
    // Devolve true se o jogador ganhou (chegou a 40), false caso contrário.
    public boolean moverJogador(Player jogador, int passosDado, List<Player> todosJogadores) {

        // Verifica se o jogador tem de saltar a jogada (pneus gastos).
        // Se a flag estiver ativa, o jogador fica parado a mudar os pneus
        // e a flag é limpa para que na próxima vez já possa jogar.
        if (jogador.saltarJogada) {
            System.out.println(jogador.name + " esta na box a mudar os pneus e salta a jogada!");
            jogador.saltarJogada = false;
            return false;
        }

        // Usa o metodo mover()
        // Este metodo soma o valor do dado à posição e limita a 40.
        jogador.mover(passosDado);
        System.out.println(jogador.name + " moveu-se para a casa " + jogador.position);

        // APLICAR EFEITOS ESPECIAIS
        // O jogador pode cair numa casa especial que o mande para outra casa
        // especial, e assim sucessivamente. Por isso usamos um ciclo while.
        //
        // Condições de paragem:
        //   - mudouPosicao == false: a casa era normal (não mudou de posição)
        //   - jogador.position >= 40: chegou à meta (ganhou)
        //   - jogador.position < 0: segurança (nunca deve acontecer)
        //   - iteracoes < 10: limite de segurança para evitar loop infinito
        int iteracoes = 0;
        boolean mudouPosicao = true;

        while (mudouPosicao && jogador.position < 40 && jogador.position >= 0 && iteracoes < 10) {
            iteracoes++;

            // Guarda a posição antes de aplicar o efeito
            int posicaoAtual = jogador.position;

            // Vai buscar a casa onde o jogador está
            Casa casaAtual = pista.get(posicaoAtual);

            // Aplica o efeito da casa (polimorfismo: cada casa faz o seu efeito)
            casaAtual.aplicarEfeito(jogador, todosJogadores);

            // Se a posição não mudou, era uma casa normal o ciclo para
            if (jogador.position == posicaoAtual) {
                mudouPosicao = false;
            } else {
                // A posição mudou: o efeito mandou o jogador para outra casa.
                // O ciclo continua para ver se essa nova casa também é especial.
                System.out.println(" -> Efeito especial! O jogador foi para a casa " + jogador.position);
            }
        }

        // Verifica se o jogador ganhou (por dado ou por efeito de casa especial)
        return verificarVitoria(jogador);
    }

    // Metodo para verificar se um jogador ganhou.
    // Ganha quem chegar ou ultrapassar a casa 40.
    public boolean verificarVitoria(Player jogador) {
        return jogador.position >= 40;
    }

    // Metodo auxiliar: devolve a casa numa determinada posição.
    // metodo para testar o board (falta fazer)
    public Casa getCasa(int posicao) {
        return pista.get(posicao);
    }
}
