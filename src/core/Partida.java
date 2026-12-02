package core;

import com.raylib.Raylib;
import com.raylib.Raylib.Vector2;
import core.entidades.Bala;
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

    private static final float INTERVALO_SPAWN_MAX = 4f;
    private static final float INTERVALO_SPAWN_MIN = 2f;

    private static final int MAXIMO_ABATES_PROGRESSO = 70;
    private static final float RAIO_ELIMINACAO_CONTATO = 256;

    private static final String[] PALAVRAS = {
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
        "Ajudar",
        "Alcançar",
        "Beber",
        "Caminhar",
        "Cantar",
        "Carregar",
        "Comer",
        "Conquistar",
        "Desviar",
        "Dormir",
        "Escrever",
        "Fugir",
        "Jogar",
        "Lançar",
        "Ler",
        "Nadar",
        "Observar",
        "Ouvir",
        "Pensar",
        "Proteger",
        "Quebrar",
        "Responder",
        "Subir",
        "Voar",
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
    private final ArrayList<Bala> balas = new ArrayList<>();
    private int inimigosAbatidos = 0;

    private float chanceSpawnDuplo = 0.2f;
    private float stampUltimoSpawn = 0f;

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

        for (Bala bala : balas) {
            bala.desenhar();
        }

        status.desenhar();
    }

    @Override
    public void atualizar() {
        float tempoDecorrido = Raylib.GetFrameTime();
        jogador.atualizar(tempoDecorrido);

        for (Bala bala : balas) {
            bala.mover(tempoDecorrido);
        }
        balas.removeIf(bala -> !bala.ativa());

        stampUltimoSpawn += tempoDecorrido;

        float progresso = Math.min(
            (float) inimigosAbatidos / MAXIMO_ABATES_PROGRESSO,
            1
        );

        float intervaloSpawn =
            INTERVALO_SPAWN_MAX -
            (INTERVALO_SPAWN_MAX - INTERVALO_SPAWN_MIN) * progresso;

        if (stampUltimoSpawn >= intervaloSpawn) {
            stampUltimoSpawn -= intervaloSpawn;
            spawnarInimigos();
        }

        for (Inimigo inimigo : inimigos) {
            inimigo.moverEmDirecao(jogador.posicao, tempoDecorrido);
        }

        processarContatoInimigo();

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
                    jogador.pontuador.incrementar(
                        inimigo.palavraChave.length()
                    );

                    if (!inimigo.ativa()) {
                        registrarAbate(inimigo);
                    }

                    encontrado = true;
                }
            }

            if (!encontrado) {
                jogador.pontuador.reiniciarSequencia();
            }
        }
    }

    private void processarContatoInimigo() {
        boolean contatou = false;

        for (Inimigo inimigo : inimigos) {
            if (
                inimigo.ativa() &&
                Math.abs(inimigo.posicao.x() - jogador.posicao.x()) <=
                    (inimigo.preenchimento.x() + jogador.preenchimento.x()) /
                        2 &&
                Math.abs(inimigo.posicao.y() - jogador.posicao.y()) <=
                    (inimigo.preenchimento.y() + jogador.preenchimento.y()) / 2
            ) {
                contatou = true;
                break;
            }
        }

        if (!contatou) {
            return;
        }

        jogador.receberDano(1);
        jogador.pontuador.reiniciarSequencia();

        for (Inimigo inimigo : inimigos) {
            if (
                inimigo.ativa() &&
                Raylib.Vector2DistanceSqr(inimigo.posicao, jogador.posicao) <=
                    RAIO_ELIMINACAO_CONTATO * RAIO_ELIMINACAO_CONTATO
            ) {
                inimigo.receberDano(inimigo.vida());
                registrarAbate(inimigo);
            }
        }
    }

    private void registrarAbate(Inimigo inimigo) {
        Vector2 origem = jogador.prepararDisparo(inimigo.posicao);
        balas.add(new Bala(origem, inimigo.posicao));
        inimigosAbatidos++;

        if (inimigosAbatidos <= MAXIMO_ABATES_PROGRESSO) {
            int eliminacoesRestantes =
                MAXIMO_ABATES_PROGRESSO - inimigosAbatidos + 1;
            chanceSpawnDuplo += (1 - chanceSpawnDuplo) / eliminacoesRestantes;
        }
    }

    private void spawnarInimigos() {
        Random rand = new Random();
        int primeiroSpawn = rand.nextInt(spawns.length);

        inimigos.add(
            new Inimigo(
                spawns[primeiroSpawn],
                PALAVRAS[rand.nextInt(PALAVRAS.length)]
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
                    PALAVRAS[rand.nextInt(PALAVRAS.length)]
                )
            );
        }
    }
}
