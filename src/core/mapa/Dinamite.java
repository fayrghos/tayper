package core.mapa;

import com.raylib.Raylib;
import com.raylib.Raylib.Vector2;
import core.sprites.FolhaSprite;
import utils.fluxo.Desenhavel;

/**
 * Representa uma dinamite posicionada no cenário.
 */
public final class Dinamite implements Desenhavel {

    private static final FolhaSprite SPRITE = carregarSprite();

    private final Vector2 posicao;

    public Dinamite(Vector2 posicao) {
        this.posicao = posicao;
    }

    private static FolhaSprite carregarSprite() {
        FolhaSprite sprite = new FolhaSprite("decoracoes/dinamite");
        Raylib.SetTextureFilter(
            sprite.getTextura(),
            Raylib.TEXTURE_FILTER_POINT
        );
        return sprite;
    }

    public Vector2 posicao() {
        return posicao;
    }

    @Override
    public void desenhar() {
        SPRITE.desenhar(posicao);
    }
}
