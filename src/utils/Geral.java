package utils;

import com.raylib.Raylib;
import com.raylib.Raylib.Vector2;
import core.mapa.Cenario;

/**
 * Coleção de funções sem propósito certo.
 */
public final class Geral {

    public static final Vector2 VETOR2 = new Vector2().x(2).y(2);

    /**
     * Checa se o jogador apertou ou está segurando uma determinada tecla.
     *
     * @param key A tecla em questão.
     * @return O estado atual da tecla.
     */
    public static boolean segurandoTecla(int key) {
        return Raylib.IsKeyPressed(key) || Raylib.IsKeyPressedRepeat(key);
    }

    /**
     * Divide um Vector2 por um determinado número.
     *
     * @param vetor O vetor a ser divido.
     * @param divisor O número divisor.
     * @return O novo vetor já dividido.
     */
    public static Raylib.Vector2 divideVetor(
        Raylib.Vector2 vetor,
        float divisor
    ) {
        return Raylib.Vector2Divide(vetor, new Vector2().x(divisor).y(divisor));
    }

    /**
     * Retorna o centro do tile na coluna e linha informadas.
     *
     * @param coluna Índice da coluna do tile.
     * @param linha Índice da linha do tile.
     * @return O centro do tile correspondente.
     */
    public static Vector2 obterCentroTile(int coluna, int linha) {
        int tamanhoTile = Cenario.TAMANHO_TILE;
        return new Vector2()
            .x(coluna * tamanhoTile + tamanhoTile / 2)
            .y(linha * tamanhoTile + tamanhoTile / 2);
    }
}
