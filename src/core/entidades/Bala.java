package core.entidades;

import com.raylib.Raylib;
import com.raylib.Raylib.Vector2;
import core.sprites.FolhaSprite;

/**
 * Efeito visual disparado quando um inimigo é eliminado.
 */
public final class Bala extends Entidade {

    private static final float VELOCIDADE = 5000;
    private static final FolhaSprite SPRITE = carregarSprite();

    private final Vector2 destino;

    public Bala(Vector2 origem, Vector2 destino) {
        super(1, copiar(origem), SPRITE);
        this.destino = copiar(destino);
    }

    private static FolhaSprite carregarSprite() {
        FolhaSprite sprite = new FolhaSprite("entidades/bala");
        Raylib.SetTextureFilter(
            sprite.getTextura(),
            Raylib.TEXTURE_FILTER_POINT
        );
        return sprite;
    }

    private static Vector2 copiar(Vector2 vetor) {
        return new Vector2().x(vetor.x()).y(vetor.y());
    }

    public void mover(float tempoDecorrido) {
        if (!ativo) {
            return;
        }

        float distanciaMovida = VELOCIDADE * tempoDecorrido;
        if (
            Raylib.Vector2DistanceSqr(posicao, destino) <=
            distanciaMovida * distanciaMovida
        ) {
            posicao = copiar(destino);
            desativar();
            return;
        }

        posicao = Raylib.Vector2MoveTowards(posicao, destino, distanciaMovida);
    }

    @Override
    public void atualizar() {
        mover(Raylib.GetFrameTime());
    }

    @Override
    public void desenhar() {
        if (ativo) {
            super.desenhar();
        }
    }
}
