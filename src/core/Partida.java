package core;

import com.raylib.Raylib;
import com.raylib.Raylib.Vector2;
import core.entidades.Inimigo;
import core.entidades.Jogador;
import core.mapa.Cenario;
import core.mecanicas.Digitador;
import core.mecanicas.Pontuador;
import java.util.ArrayList;
import ui.conjuntos.BarraStatus;
import utils.Geral;
import utils.fluxo.Atualizavel;
import utils.fluxo.Desenhavel;

/**
 * Carrega a lógica de uma partida jogável inteira.
 */
public final class Partida implements Atualizavel, Desenhavel {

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

    public Partida() {
        this.status = new BarraStatus(jogador, digitador);

        for (Vector2 spawn : spawns) {
            inimigos.add(new Inimigo(spawn, "A"));
        }
    }

    @Override
    public void desenhar() {
        cenario.desenhar();

        jogador.desenhar();
        for (Inimigo inimigo : inimigos) {
            inimigo.desenhar();
        }

        status.desenhar();
    }

    @Override
    public void atualizar() {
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
                    encontrado = true;
                }
            }

            if (!encontrado) {
                jogador.receberDano(1);
                jogador.pontuador.reiniciarSequencia();
            }
        }
    }
}
