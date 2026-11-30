package core.mapa;

import com.raylib.Raylib;
import core.Jogo;
import ui.conjuntos.BarraStatus;
import utils.fluxo.Desenhavel;

/**
 * Desenha o cenário como uma grade de tiles alinhada à área de jogo.
 */
public final class Cenario implements Desenhavel {

    public static final int TAMANHO_TILE = 64;

    private static final int ALTURA = Jogo.ALTURA - BarraStatus.ALTURA;
    private static final int COLUNAS = 21;
    private static final int LINHAS = 9;

    private final Tile[][] tiles = new Tile[LINHAS][COLUNAS];

    // TODO: Substituir por sistema de texturas
    private enum Tile {
        GRAMA_ESCURA(Raylib.GetColor(0x295400FF)),
        GRAMA_CLARA(Raylib.GetColor(0x377000FF));

        private final Raylib.Color cor;

        Tile(Raylib.Color cor) {
            this.cor = cor;
        }
    }

    public Cenario() {
        for (int linha = 0; linha < LINHAS; linha++) {
            for (int coluna = 0; coluna < COLUNAS; coluna++) {
                tiles[linha][coluna] =
                    (linha + coluna) % 2 == 0
                        ? Tile.GRAMA_ESCURA
                        : Tile.GRAMA_CLARA;
            }
        }
    }

    @Override
    public void desenhar() {
        for (int linha = 0; linha < LINHAS; linha++) {
            int y = linha * TAMANHO_TILE;
            int altura = Math.min(TAMANHO_TILE, ALTURA - y);

            for (int coluna = 0; coluna < COLUNAS; coluna++) {
                int x = coluna * TAMANHO_TILE;
                int largura = Math.min(TAMANHO_TILE, Jogo.LARGURA - x);

                Raylib.DrawRectangle(
                    x,
                    y,
                    largura,
                    altura,
                    tiles[linha][coluna].cor
                );
            }
        }
    }
}
