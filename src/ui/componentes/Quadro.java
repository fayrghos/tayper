package ui.componentes;

import com.raylib.Colors;
import com.raylib.Raylib;
import com.raylib.Raylib.Color;
import com.raylib.Raylib.Rectangle;
import com.raylib.Raylib.Vector2;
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
        Raylib.DrawRectangleRec(interior, corFundo);
    }
}
