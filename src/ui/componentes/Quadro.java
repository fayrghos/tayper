package ui.componentes;

import com.raylib.Colors;
import com.raylib.Raylib;
import com.raylib.Raylib.Color;
import com.raylib.Raylib.Rectangle;
import com.raylib.Raylib.Vector2;
import core.sprites.FolhaSprite;
import utils.Geral;
import utils.fluxo.Desenhavel;

/**
 * Implementa quadros reutilizáveis.
 */
public class Quadro implements Desenhavel {

    private static final int ESPESSURA = 5;

    protected Color corFundo;

    protected Vector2 posicao;
    protected Vector2 tamanho;

    public Vector2 posicao() {
        return this.posicao;
    }

    public Vector2 tamanho() {
        return this.tamanho;
    }

    private FolhaSprite texturaFundo;

    public Quadro(Vector2 posicao, Vector2 tamanho, boolean centralizar) {
        this.posicao = posicao;
        this.tamanho = tamanho;
        this.corFundo = Colors.WHITE;

        if (centralizar) {
            this.posicao = Raylib.Vector2Subtract(
                this.posicao,
                Geral.divideVetor(this.tamanho, 2)
            );
        }
    }

    /**
     * Define a cor de fundo do quadro.
     *
     * @param novaCor A nova cor de fundo.
     */
    public void definirCorFundo(Color novaCor) {
        this.corFundo = novaCor;
    }

    /**
     * Define uma textura que será repetida no fundo do quadro.
     *
     * @param textura A textura usada no fundo.
     */
    public void definirTexturaFundo(FolhaSprite textura) {
        this.texturaFundo = textura;
        Raylib.SetTextureFilter(
            textura.getTextura(),
            Raylib.TEXTURE_FILTER_POINT
        );
    }

    @Override
    public void desenhar() {
        Rectangle contorno = new Rectangle()
            .x(this.posicao.x() - ESPESSURA)
            .y(this.posicao.y() - ESPESSURA)
            .width(this.tamanho.x() + ESPESSURA * 2)
            .height(this.tamanho.y() + ESPESSURA * 2);
        Raylib.DrawRectangleRec(contorno, Colors.BLACK);

        Rectangle interior = new Rectangle()
            .x(this.posicao.x())
            .y(this.posicao.y())
            .width(this.tamanho.x())
            .height(this.tamanho.y());

        if (texturaFundo == null) {
            Raylib.DrawRectangleRec(interior, corFundo);
        } else {
            desenharTexturaFundo();
        }
    }

    /**
     * Preenche o interior do quadro repetindo a textura em tiles.
     */
    private void desenharTexturaFundo() {
        var textura = texturaFundo.getTextura();
        int tamanhoTile = FolhaSprite.TAMANHO_AMPLIADO;
        float escalaFonte = (float) FolhaSprite.TAMANHO_NORMAL / tamanhoTile;

        for (float y = 0; y < tamanho.y(); y += tamanhoTile) {
            float alturaTile = Math.min(tamanhoTile, tamanho.y() - y);

            for (float x = 0; x < tamanho.x(); x += tamanhoTile) {
                float larguraTile = Math.min(tamanhoTile, tamanho.x() - x);
                Raylib.DrawTexturePro(
                    textura,
                    new Rectangle()
                        .width(larguraTile * escalaFonte)
                        .height(alturaTile * escalaFonte),
                    new Rectangle()
                        .x(posicao.x() + x)
                        .y(posicao.y() + y)
                        .width(larguraTile)
                        .height(alturaTile),
                    Raylib.Vector2Zero(),
                    0f,
                    Colors.WHITE
                );
            }
        }
    }
}
