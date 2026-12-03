package core.mapa;

import com.raylib.Raylib;

/**
 * Representa um tile no mapa do jogo.
 */
public record PosicaoTile(int coluna, int linha) {
    /**
     * Converte a posição do tile para o centro em coordenadas da tela.
     *
     * @return O centro do tile em coordenadas da tela.
     */
    public Raylib.Vector2 centro() {
        return new Raylib.Vector2()
            .x(coluna * Cenario.TAMANHO_TILE + Cenario.TAMANHO_TILE / 2)
            .y(linha * Cenario.TAMANHO_TILE + Cenario.TAMANHO_TILE / 2);
    }
}
