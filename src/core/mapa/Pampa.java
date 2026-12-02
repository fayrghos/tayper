package core.mapa;

import com.raylib.Raylib;
import core.sprites.FolhaSprite;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import utils.fluxo.Desenhavel;

/**
 * Desenha uma pampa composta por quatro tiles a partir do canto inferior esquerdo.
 */
final class Pampa implements Desenhavel {

    private record Parte(
        String sprite,
        int deslocamentoColuna,
        int deslocamentoLinha
    ) {}

    private static final List<Parte> PARTES = List.of(
        new Parte("decoracoes/pampa_se", 0, -1),
        new Parte("decoracoes/pampa_sd", 1, -1),
        new Parte("decoracoes/pampa_ie", 0, 0),
        new Parte("decoracoes/pampa_id", 1, 0)
    );

    private static final Map<String, FolhaSprite> SPRITES = carregarSprites();

    /**
     * Carrega e configura os sprites que compõem a pampa.
     *
     * @return Os sprites indexados por seus caminhos.
     */
    private static Map<String, FolhaSprite> carregarSprites() {
        Map<String, FolhaSprite> sprites = new HashMap<>();
        for (Parte parte : PARTES) {
            sprites.computeIfAbsent(parte.sprite(), FolhaSprite::new);
        }

        for (FolhaSprite sprite : sprites.values()) {
            Raylib.SetTextureFilter(
                sprite.getTextura(),
                Raylib.TEXTURE_FILTER_POINT
            );
        }
        return Map.copyOf(sprites);
    }

    private final int colunaInferiorEsquerda;

    private final int linhaInferiorEsquerda;

    Pampa(int colunaInferiorEsquerda, int linhaInferiorEsquerda) {
        this.colunaInferiorEsquerda = colunaInferiorEsquerda;
        this.linhaInferiorEsquerda = linhaInferiorEsquerda;
    }

    @Override
    public void desenhar() {
        for (Parte parte : PARTES) {
            float x =
                (colunaInferiorEsquerda + parte.deslocamentoColuna()) *
                    Cenario.TAMANHO_TILE +
                Cenario.TAMANHO_TILE / 2f;
            float y =
                (linhaInferiorEsquerda + parte.deslocamentoLinha()) *
                    Cenario.TAMANHO_TILE +
                Cenario.TAMANHO_TILE / 2f;

            SPRITES.get(parte.sprite()).desenhar(
                new Raylib.Vector2().x(x).y(y)
            );
        }
    }
}
