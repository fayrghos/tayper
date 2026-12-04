package utils;

import com.raylib.Raylib;
import com.raylib.Raylib.Image;
import com.raylib.Raylib.Vector2;
import core.mapa.Cenario;

/**
 * Coleção de funções sem propósito certo.
 */
public final class Geral {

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

    /**
     * Corrige um bug relacionados ao RGB do ícone do programa.
     *
     * @param imagem A imagem crua.
     * @return A imagem processada.
     */
    public static Image processarIcone(Image imagem) {
        Raylib.ImageFormat(imagem, Raylib.PIXELFORMAT_UNCOMPRESSED_R8G8B8A8);

        int tamanho = Math.multiplyExact(
            Math.multiplyExact(imagem.width(), imagem.height()),
            4
        );

        var pixels = imagem.data().position(0).limit(tamanho).asByteBuffer();

        for (int indice = 0; indice < tamanho; indice += 4) {
            pixels.put(indice, pixels.get(indice + 3));
            pixels.put(indice + 1, pixels.get(indice + 2));
            pixels.put(indice + 2, pixels.get(indice + 1));
            pixels.put(indice + 3, pixels.get(indice));
        }

        return imagem;
    }

    /**
     * Checa se o jogador apertou ou está segurando uma determinada tecla.
     *
     * @param key A tecla em questão.
     * @return O estado atual da tecla.
     */
    public static boolean segurandoTecla(int key) {
        return Raylib.IsKeyPressed(key) || Raylib.IsKeyPressedRepeat(key);
    }
}
