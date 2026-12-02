package core.entidades;

import com.raylib.Raylib;
import com.raylib.Raylib.Vector2;
import core.mecanicas.Pontuador;
import core.sprites.FolhaSprite;

/**
 * Representa um sobrevivente.
 */
public final class Jogador extends Entidade {

    public Pontuador pontuador;

    private int frameSprite;
    private float tempoArmaLevantada;

    public Jogador(Vector2 posicao) {
        super(3, posicao, new FolhaSprite("entidades/sobrevivente"));
        this.pontuador = new Pontuador();
    }

    /**
     * Levanta a arma na direção do alvo e retorna a origem do disparo.
     *
     * @param alvo A posição do alvo do disparo.
     * @return A posição de origem do projétil.
     */
    public Vector2 prepararDisparo(Vector2 alvo) {
        int lado = alvo.x() < posicao.x() ? -1 : 1;
        frameSprite = lado < 0 ? 1 : 2;
        tempoArmaLevantada = 2;

        return new Vector2()
            .x(posicao.x() + (lado * FolhaSprite.TAMANHO_AMPLIADO) / 2)
            .y(posicao.y());
    }

    @Override
    public void atualizar() {
        atualizar(Raylib.GetFrameTime());
    }

    /**
     * Atualiza o tempo da animação de disparo.
     *
     * @param tempoDecorrido O tempo decorrido desde a atualização anterior.
     */
    public void atualizar(float tempoDecorrido) {
        if (tempoArmaLevantada <= 0) {
            return;
        }

        tempoArmaLevantada -= tempoDecorrido;
        if (tempoArmaLevantada <= 0) {
            tempoArmaLevantada = 0;
            frameSprite = 0;
        }
    }

    @Override
    public void desenhar() {
        sprites.desenhar(frameSprite, posicao);
    }
}
