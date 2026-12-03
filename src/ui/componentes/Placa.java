package ui.componentes;

import com.raylib.Colors;
import com.raylib.Raylib;
import com.raylib.Raylib.Vector2;
import utils.Geral;

/**
 * Implementa quadros especializados em exibir texto.
 */
public class Placa extends Quadro {

    protected Texto texto;

    private Quadro seletores[] = new Quadro[2];

    private void gerarSeletores() {
        // Facilmente o código mais feio que eu já fiz
        for (int i = 0; i < seletores.length; i++) {
            seletores[i] = new Quadro(
                Raylib.Vector2Add(
                    posicao,
                    new Vector2()
                        .y(tamanho.y() / 2)
                        .x(i % 2 == 0 ? -32 : tamanho.x() + 32)
                ),
                new Vector2().x(16).y(16),
                true
            );
        }
    }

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

        gerarSeletores();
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
     * Desenha seletores ao lado da caixa.
     * Projetado para ser utilizado com botões de menu.
     */
    public void desenharSeletores() {
        for (int i = 0; i < seletores.length; i++) {
            seletores[i].desenhar();
        }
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
