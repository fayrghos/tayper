package core;

import com.raylib.Raylib;
import com.raylib.Raylib.Vector2;
import core.efeitos.Explosao;
import core.entidades.Bala;
import core.entidades.Inimigo;
import core.entidades.Jogador;
import core.mapa.Cenario;
import core.mapa.Dinamite;
import core.mapa.PosicaoTile;
import core.mecanicas.Digitador;
import core.mecanicas.Spawner;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import ui.conjuntos.BarraStatus;
import utils.Geral;
import utils.fluxo.Atualizavel;
import utils.fluxo.Desenhavel;

/**
 * Carrega a lógica de uma partida jogável inteira.
 */
public final class Partida implements Atualizavel, Desenhavel {

    private static final float RAIO_ELIMINACAO_CONTATO = 256f;
    private static final float DURACAO_EFEITO_EXPLOSAO = 5f;

    public final Jogador jogador = new Jogador(Geral.obterCentroTile(10, 4));

    public final BarraStatus status;
    public final Cenario cenario = new Cenario();
    public final Digitador digitador = new Digitador();

    private boolean pausada = false;

    public ArrayList<Inimigo> inimigos = new ArrayList<>();
    private final ArrayList<Bala> balas = new ArrayList<>();
    private final ArrayList<Explosao> explosoes = new ArrayList<>();
    private final ArrayList<Dinamite> dinamites = new ArrayList<>(
        List.of(
            new Dinamite(new PosicaoTile(10, 3).centro()),
            new Dinamite(new PosicaoTile(10, 5).centro())
        )
    );

    private final Spawner geradorInimigos = new Spawner();

    public Partida() {
        this.status = new BarraStatus(jogador, digitador);
    }

    public void alternarPausa() {
        pausada = !pausada;
    }

    @Override
    public void atualizar() {
        float tempoDecorrido = Raylib.GetFrameTime();
        jogador.atualizar(tempoDecorrido);
        atualizarExplosoes(tempoDecorrido);

        for (Bala bala : balas) {
            bala.mover(tempoDecorrido);
        }
        balas.removeIf(bala -> !bala.ativa());

        inimigos.addAll(geradorInimigos.atualizar(tempoDecorrido));

        for (Inimigo inimigo : inimigos) {
            inimigo.moverEmDirecao(jogador.posicao, tempoDecorrido);
        }
        inimigos.removeIf(inimigo -> !inimigo.ativa());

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
                        dispararEm(inimigo);
                        geradorInimigos.registrarAbate();
                    }

                    encontrado = true;
                }
            }

            if (!encontrado && !entrada.isEmpty()) {
                jogador.pontuador.reiniciarSequencia();
            }
        }
    }

    @Override
    public void desenhar() {
        cenario.desenhar();

        for (Dinamite dinamite : dinamites) {
            dinamite.desenhar();
        }

        jogador.desenhar();

        // Inimigos antigos devem ter prioridade
        for (int i = inimigos.size() - 1; i >= 0; i--) {
            inimigos.get(i).desenhar();
        }

        for (Bala bala : balas) {
            bala.desenhar();
        }

        for (Explosao explosao : explosoes) {
            explosao.desenhar();
        }

        status.desenhar();
    }

    public void desenharMinimo() {
        cenario.desenhar();
        status.desenharMinimo();
    }

    public boolean estaPausada() {
        return pausada;
    }

    /**
     * Atualiza as animações de explosão e remove as que terminaram.
     *
     * @param tempoDecorrido O tempo decorrido desde a atualização anterior.
     */
    private void atualizarExplosoes(float tempoDecorrido) {
        for (Explosao explosao : explosoes) {
            explosao.atualizar(tempoDecorrido);
        }

        explosoes.removeIf(Explosao::terminou);
    }

    /**
     * Anima o jogador e cria um projétil em direção ao inimigo eliminado.
     *
     * @param inimigo O inimigo atingido pelo disparo.
     */
    private void dispararEm(Inimigo inimigo) {
        Vector2 origem = jogador.prepararDisparo(inimigo.posicao);
        balas.add(new Bala(origem, inimigo.posicao));
    }

    /**
     * Detecta contato entre inimigos e o jogador e aplica as consequências.
     */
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

        Optional<Vector2> posicaoExplosao =
            jogador.vida() > 1
                ? detonarDinamiteMaisProxima(jogador.posicao)
                : Optional.empty();

        if (posicaoExplosao.isPresent()) {
            explosoes.add(new Explosao(posicaoExplosao.get()));
            geradorInimigos.inibirPor(DURACAO_EFEITO_EXPLOSAO);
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
                geradorInimigos.registrarAbate();
            }
        }

        if (posicaoExplosao.isPresent()) {
            for (Inimigo inimigo : inimigos) {
                if (inimigo.ativa()) {
                    inimigo.aplicarLentidao(DURACAO_EFEITO_EXPLOSAO);
                }
            }
        }
    }

    private Optional<Vector2> detonarDinamiteMaisProxima(Vector2 origem) {
        if (dinamites.isEmpty()) {
            return Optional.empty();
        }

        int indiceMaisProximo = 0;
        float menorDistancia = Float.MAX_VALUE;

        for (int i = 0; i < dinamites.size(); i++) {
            float distancia = Raylib.Vector2DistanceSqr(
                origem,
                dinamites.get(i).posicao()
            );
            if (distancia < menorDistancia) {
                menorDistancia = distancia;
                indiceMaisProximo = i;
            }
        }

        return Optional.of(dinamites.remove(indiceMaisProximo).posicao());
    }
}
