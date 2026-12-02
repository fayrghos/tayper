package core.efeitos;

import com.raylib.Raylib.Vector2;
import core.sprites.FolhaSprite;

/**
 * Animação visual de uma explosão.
 */
public final class Explosao {

    private static final float DURACAO = 0.5f;
    private static final int QUANTIDADE_FRAMES = 5;
    private static final int TAMANHO = 512;
    private static final FolhaSprite SPRITE = new FolhaSprite(
        "efeitos/explosao"
    );

    private final Vector2 posicao;
    private float tempoDecorrido;

    public Explosao(Vector2 posicao) {
        this.posicao = posicao;
    }

    /**
     * Avança a animação pelo tempo informado.
     *
     * @param tempo O tempo decorrido desde a atualização anterior.
     */
    public void atualizar(float tempo) {
        tempoDecorrido += tempo;
    }

    /**
     * Verifica se todos os frames da explosão já foram exibidos.
     *
     * @return {@code true} quando a animação terminou.
     */
    public boolean terminou() {
        return tempoDecorrido >= DURACAO;
    }

    /**
     * Desenha o frame atual da explosão.
     */
    public void desenhar() {
        int frame = Math.min(
            (int) ((tempoDecorrido / DURACAO) * QUANTIDADE_FRAMES),
            QUANTIDADE_FRAMES - 1
        );
        SPRITE.desenhar(frame, posicao, TAMANHO);
    }
}
