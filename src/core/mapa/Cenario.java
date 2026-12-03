package core.mapa;

import com.raylib.Raylib;
import core.Jogo;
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
        GRAMA("chao/grama"),
        TERRA("chao/terra");

        private final String nomeSprite;

        TipoTile(String nomeSprite) {
            this.nomeSprite = nomeSprite;
        }
    }

    private record GrupoDecalques(String sprite, List<PosicaoTile> posicoes) {}

    private record GrupoTiles(TipoTile tipo, List<PosicaoTile> posicoes) {}

    private static final List<GrupoDecalques> DECALQUES = List.of(
        new GrupoDecalques(
            "decoracoes/buraco",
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

    private static final List<Pampa> PAMPAS = List.of(new Pampa(11, 2));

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
                new PosicaoTile(11, 1),
                new PosicaoTile(12, 1),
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

    /**
     * Preenche o mapa repetindo a textura informada em todos os tiles.
     *
     * @param textura A textura a ser repetida pelo mapa.
     */
    public static void desenharTextura(FolhaSprite textura) {
        Raylib.SetTextureFilter(
            textura.getTextura(),
            Raylib.TEXTURE_FILTER_POINT
        );

        for (int y = 0; y < Jogo.ALTURA; y += TAMANHO_TILE) {
            for (int x = 0; x < Jogo.LARGURA; x += TAMANHO_TILE) {
                textura.desenhar(
                    new Raylib.Vector2()
                        .x(x + TAMANHO_TILE / 2)
                        .y(y + TAMANHO_TILE / 2)
                );
            }
        }
    }

    /**
     * Carrega os sprites usados pelos tiles e decalques do cenário.
     *
     * @return Os sprites indexados por seus caminhos.
     */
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
        desenharTextura(SPRITES.get(TipoTile.GRAMA.nomeSprite));

        for (int linha = 0; linha < LINHAS; linha++) {
            for (int coluna = 0; coluna < COLUNAS; coluna++) {
                TipoTile tipo = tiles[linha][coluna];
                if (tipo == TipoTile.GRAMA) {
                    continue;
                }

                SPRITES.get(tipo.nomeSprite).desenhar(
                    new PosicaoTile(coluna, linha).centro()
                );
            }
        }

        for (GrupoDecalques grupo : DECALQUES) {
            FolhaSprite sprite = SPRITES.get(grupo.sprite());
            for (PosicaoTile posicao : grupo.posicoes()) {
                sprite.desenhar(posicao.centro());
            }
        }

        for (Pampa pampa : PAMPAS) {
            pampa.desenhar();
        }
    }
}
