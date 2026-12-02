package core.mapa;

import com.raylib.Raylib;
import core.sprites.FolhaSprite;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import utils.fluxo.Desenhavel;

/**
 * Desenha o cenário como uma grade de tiles alinhada à área de jogo.
 */
public final class Cenario implements Desenhavel {

    public static final int TAMANHO_TILE = 64;

    private static final int COLUNAS = 21;
    private static final int LINHAS = 9;

    private enum TipoTile {
        GRAMA("grama");

        private final String nomeSprite;

        TipoTile(String nomeSprite) {
            this.nomeSprite = nomeSprite;
        }
    }

    private record PosicaoTile(int coluna, int linha) {
        Raylib.Vector2 centro() {
            return new Raylib.Vector2()
                .x(coluna * TAMANHO_TILE + TAMANHO_TILE / 2)
                .y(linha * TAMANHO_TILE + TAMANHO_TILE / 2);
        }
    }

    private record GrupoDecalques(String sprite, List<PosicaoTile> posicoes) {}

    private static final List<GrupoDecalques> DECALQUES = List.of(
        new GrupoDecalques(
            "buraco",
            List.of(
                new PosicaoTile(1, 1),
                new PosicaoTile(1, 4),
                new PosicaoTile(1, 7),
                new PosicaoTile(19, 1),
                new PosicaoTile(19, 4),
                new PosicaoTile(19, 7)
            )
        )
    );

    private static final Map<String, FolhaSprite> SPRITES = carregarSprites();

    private final TipoTile[][] tiles = new TipoTile[LINHAS][COLUNAS];

    public Cenario() {
        for (int linha = 0; linha < LINHAS; linha++) {
            for (int coluna = 0; coluna < COLUNAS; coluna++) {
                tiles[linha][coluna] = TipoTile.GRAMA;
            }
        }
    }

    private static Map<String, FolhaSprite> carregarSprites() {
        Map<String, FolhaSprite> sprites = new HashMap<>();

        for (TipoTile tipo : TipoTile.values()) {
            sprites.computeIfAbsent(tipo.nomeSprite, FolhaSprite::new);
        }

        for (GrupoDecalques grupo : DECALQUES) {
            sprites.computeIfAbsent(grupo.sprite(), FolhaSprite::new);
        }

        for (FolhaSprite sprite : sprites.values()) {
            Raylib.SetTextureFilter(
                sprite.getTextura(),
                Raylib.TEXTURE_FILTER_POINT
            );
        }

        return Map.copyOf(sprites);
    }

    @Override
    public void desenhar() {
        for (int linha = 0; linha < LINHAS; linha++) {
            int y = linha * TAMANHO_TILE;

            for (int coluna = 0; coluna < COLUNAS; coluna++) {
                int x = coluna * TAMANHO_TILE;
                SPRITES.get(tiles[linha][coluna].nomeSprite).desenhar(
                    new Raylib.Vector2()
                        .x(x + TAMANHO_TILE / 2)
                        .y(y + TAMANHO_TILE / 2)
                );
            }
        }

        for (GrupoDecalques grupo : DECALQUES) {
            FolhaSprite sprite = SPRITES.get(grupo.sprite());
            for (PosicaoTile posicao : grupo.posicoes()) {
                sprite.desenhar(posicao.centro());
            }
        }
    }
}
