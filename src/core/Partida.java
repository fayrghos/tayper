package core;

import com.raylib.Raylib;
import com.raylib.Raylib.Vector2;
import core.entidades.Inimigo;
import core.entidades.Jogador;
import core.mapa.Cenario;
import core.mecanicas.Digitador;
import core.mecanicas.Pontuador;
import java.util.ArrayList;
import java.util.Random;
import ui.conjuntos.BarraStatus;
import utils.Geral;
import utils.fluxo.Atualizavel;
import utils.fluxo.Desenhavel;

/**
 * Carrega a lógica de uma partida jogável inteira.
 */
public final class Partida implements Atualizavel, Desenhavel {

    private static final float INTERVALO_INICIAL_SPAWN = 4;
    private static final float INTERVALO_MINIMO_SPAWN = 2;

    private static final int ELIMINACOES_PARA_PROGRESSAO_MAXIMA = 50;
    private static final String[] VERBOS = {
        "Andar",
        "Baixar",
        "Correr",
        "Pular",
        "Saltar",
        "Lutar",
        "Atacar",
        "Defender",
        "Esquivar",
        "Buscar",
        "Caçar",
        "Vencer",
        "Perseguir",
        "Avançar",
        "Recuar",
        "Girar",
        "Parar",
        "Gritar",
        "Morder",
        "Bater",
    };

    public final Jogador jogador = new Jogador(Geral.obterCentroTile(10, 4));
    public final BarraStatus status;

    public final Cenario cenario = new Cenario();

    private static final Vector2[] spawns = new Vector2[] {
        Geral.obterCentroTile(1, 1),
        Geral.obterCentroTile(1, 4),
        Geral.obterCentroTile(1, 7),
        Geral.obterCentroTile(19, 1),
        Geral.obterCentroTile(19, 4),
        Geral.obterCentroTile(19, 7),
    };

    public final Digitador digitador = new Digitador();
    public final Pontuador pontuador = new Pontuador();

    public ArrayList<Inimigo> inimigos = new ArrayList<>();

    private float chanceSpawnDuplo = 0.2f;
    private float tempoUltimoSpawn;
    private int inimigosEliminados;

    public Partida() {
        this.status = new BarraStatus(jogador, digitador);
    }

    @Override
    public void desenhar() {
        cenario.desenhar();

        jogador.desenhar();

        // Inimigos antigos devem ter prioridade
        for (int i = inimigos.size() - 1; i >= 0; i--) {
            inimigos.get(i).desenhar();
        }

        status.desenhar();
    }

    @Override
    public void atualizar() {
        float tempoDecorrido = Raylib.GetFrameTime();
        tempoUltimoSpawn += tempoDecorrido;

        float progresso = Math.min(
            (float) inimigosEliminados / ELIMINACOES_PARA_PROGRESSAO_MAXIMA,
            1
        );

        float intervaloSpawn =
            INTERVALO_INICIAL_SPAWN -
            (INTERVALO_INICIAL_SPAWN - INTERVALO_MINIMO_SPAWN) * progresso;

        if (tempoUltimoSpawn >= intervaloSpawn) {
            tempoUltimoSpawn -= intervaloSpawn;
            spawnarInimigos();
        }

        for (Inimigo inimigo : inimigos) {
            inimigo.moverEmDirecao(jogador.posicao, tempoDecorrido);
        }

        digitador.atualizar();

        if (Raylib.IsKeyPressed(Raylib.KEY_ENTER)) {
            String entrada = digitador.extrairTexto();

            boolean encontrado = false;
            for (Inimigo inimigo : inimigos) {
                if (!inimigo.ativa()) {
                    continue;
                }

                if (inimigo.testarPalavra(entrada)) {
                    jogador.causarDano(inimigo);
                    jogador.pontuador.incrementar(10);

                    if (!inimigo.ativa()) {
                        inimigosEliminados++;
                        if (
                            inimigosEliminados <=
                            ELIMINACOES_PARA_PROGRESSAO_MAXIMA
                        ) {
                            int eliminacoesRestantes =
                                ELIMINACOES_PARA_PROGRESSAO_MAXIMA -
                                inimigosEliminados +
                                1;
                            chanceSpawnDuplo +=
                                (1 - chanceSpawnDuplo) / eliminacoesRestantes;
                        }
                    }

                    encontrado = true;
                }
            }

            if (!encontrado) {
                jogador.receberDano(1);
                jogador.pontuador.reiniciarSequencia();
            }
        }
    }

    private void spawnarInimigos() {
        Random rand = new Random();

        int primeiroSpawn = rand.nextInt(spawns.length);
        inimigos.add(
            new Inimigo(
                spawns[primeiroSpawn],
                VERBOS[rand.nextInt(VERBOS.length)]
            )
        );

        if (rand.nextFloat() < chanceSpawnDuplo) {
            int segundoSpawn = rand.nextInt(spawns.length - 1);
            if (segundoSpawn >= primeiroSpawn) {
                segundoSpawn++;
            }
            inimigos.add(
                new Inimigo(
                    spawns[segundoSpawn],
                    VERBOS[rand.nextInt(VERBOS.length)]
                )
            );
        }
    }
}
