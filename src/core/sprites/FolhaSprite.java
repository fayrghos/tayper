package core.sprites;

import com.raylib.Colors;
import com.raylib.Raylib;
import com.raylib.Raylib.Rectangle;
import com.raylib.Raylib.Texture;
import com.raylib.Raylib.Vector2;

/**
 * Uma folha de sprites para objetos do jogo.
 */
public class FolhaSprite {

    public static final int TAMANHO_NORMAL = 32;
    public static final int TAMANHO_AMPLIADO = 64;

    /**
     * Carrega uma textura e verifica se ela é válida.
     *
     * @param nomeTextura O caminho da textura dentro da pasta de assets.
     * @return A textura carregada.
     */
    private static Texture carregarTextura(String nomeTextura) {
        var textura = Raylib.LoadTexture(nomeTextura);

        if (!Raylib.IsTextureValid(textura)) {
            throw new NullPointerException("Textura não encontrada");
        }

        return textura;
    }

    private Texture textura;

    public FolhaSprite(String nomeTextura) {
        this.textura = carregarTextura(
            String.format("assets/%s.png", nomeTextura)
        );
    }

    /**
     * Desenha o primeiro frame centralizado na posição informada.
     *
     * @param posicao O centro do sprite na tela.
     */
    public void desenhar(Vector2 posicao) {
        desenhar(0, posicao);
    }

    /**
     * Desenha um frame no tamanho ampliado padrão.
     *
     * @param indiceFrame O índice do frame na folha de sprites.
     * @param posicao O centro do sprite na tela.
     */
    public void desenhar(int indiceFrame, Vector2 posicao) {
        desenhar(indiceFrame, posicao, TAMANHO_AMPLIADO);
    }

    /**
     * Desenha um frame com o tamanho especificado.
     *
     * @param indiceFrame O índice do frame na folha de sprites.
     * @param posicao O centro do sprite na tela.
     * @param tamanho A largura e altura do sprite desenhado.
     */
    public void desenhar(int indiceFrame, Vector2 posicao, int tamanho) {
        Raylib.DrawTexturePro(
            textura,
            new Rectangle()
                .x(TAMANHO_NORMAL * indiceFrame)
                .width(TAMANHO_NORMAL)
                .height(TAMANHO_NORMAL),
            new Rectangle()
                .x(posicao.x() - tamanho / 2)
                .y(posicao.y() - tamanho / 2)
                .width(tamanho)
                .height(tamanho),
            Raylib.Vector2Zero(),
            0f,
            Colors.WHITE
        );
    }

    /**
     * Obtém a textura carregada por esta folha de sprites.
     *
     * @return A textura associada à folha.
     */
    public Texture getTextura() {
        return textura;
    }
}
