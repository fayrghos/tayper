package ui.componentes;

import com.raylib.Colors;
import com.raylib.Raylib;
import com.raylib.Raylib.Rectangle;
import com.raylib.Raylib.Vector2;
import utils.Geral;

/**
 * Implementa quadros especializados em exibir texto.
 */
public class Placa extends Quadro {

    protected Texto texto;

    public Placa(
        String linha,
        Vector2 posicao,
        Vector2 tamanho,
        boolean centralizar
    ) {
        super(posicao, tamanho, centralizar);
        this.texto = new Texto(
            linha,
            24,
            Raylib.Vector2Add(this.posicao, Geral.divideVetor(tamanho, 2)),
            Colors.BLACK
        );
    }

    /**
     * Substitui o texto exibido pela placa.
     *
     * @param novoTexto O novo texto da placa.
     */
    public void definirTexto(String novoTexto) {
        this.texto.linha = novoTexto;
    }

    @Override
    public void desenhar() {
        super.desenhar();
        texto.desenhar();
    }

    /**
     * Desenha uma moldura de seleção ao redor dessa caixa.
     * Projetado para ser utilizado com botões de menu.
     */
    public void desenharMoldura() {
        Rectangle exterior = new Rectangle()
            .x(this.posicao.x() - 15)
            .y(this.posicao.y() - 15)
            .width(this.tamanho.x() + 30)
            .height(this.tamanho.y() + 30);
        Raylib.DrawRectangleLinesEx(exterior, 5, Colors.BLACK);
    }

    /**
     * Move a placa e o texto junto com ela.
     *
     * @param deslocamento O deslocamento aplicado à placa.
     */
    public void mover(Vector2 deslocamento) {
        this.posicao = Raylib.Vector2Add(this.posicao, deslocamento);
        this.texto.posicao = Raylib.Vector2Add(
            this.texto.posicao,
            deslocamento
        );
    }

    /**
     * Retorna o texto da placa.
     */
    public Texto texto() {
        return this.texto;
    }
}
