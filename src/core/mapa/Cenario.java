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
        GRAMA("grama"),
        TERRA("terra");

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

    private record GrupoTiles(TipoTile tipo, List<PosicaoTile> posicoes) {}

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
        ),
        new GrupoDecalques(
            "dinamite",
            List.of(new PosicaoTile(10, 3), new PosicaoTile(10, 5))
        )
    );

    private static final List<GrupoTiles> GRUPOS_TILES = List.of(
        new GrupoTiles(
            TipoTile.TERRA,
            List.of(
                new PosicaoTile(3, 0),
                new PosicaoTile(3, 1),
                new PosicaoTile(3, 2),
                new PosicaoTile(17, 6),
                new PosicaoTile(17, 7),
                new PosicaoTile(17, 8),
                new PosicaoTile(9, 3),
                new PosicaoTile(9, 4),
                new PosicaoTile(9, 5),
                new PosicaoTile(10, 3),
                new PosicaoTile(10, 4),
                new PosicaoTile(10, 5),
                new PosicaoTile(11, 3),
                new PosicaoTile(11, 4),
                new PosicaoTile(11, 5),
                new PosicaoTile(8, 5),
                new PosicaoTile(11, 6),
                new PosicaoTile(10, 6),
                new PosicaoTile(11, 2),
                new PosicaoTile(12, 2),
                new PosicaoTile(12, 3)
            )
        )
    );

    private static final Map<String, FolhaSprite> SPRITES = carregarSprites();

    private final TipoTile[][] tiles = new TipoTile[LINHAS][COLUNAS];

    public Cenario() {
        for (int linha = 0; linha < LINHAS; linha++) {
            for (int coluna = 0; coluna < COLUNAS; coluna++) {
                tiles[linha][coluna] =
                    coluna < 3 || coluna >= COLUNAS - 3
                        ? TipoTile.TERRA
                        : TipoTile.GRAMA;
            }
        }

        for (GrupoTiles grupo : GRUPOS_TILES) {
            for (PosicaoTile posicao : grupo.posicoes()) {
                tiles[posicao.linha()][posicao.coluna()] = grupo.tipo();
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
