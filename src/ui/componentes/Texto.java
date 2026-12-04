package ui.componentes;

import com.raylib.Raylib;
import com.raylib.Raylib.Color;
import com.raylib.Raylib.Font;
import com.raylib.Raylib.Vector2;
import utils.Geral;
import utils.fluxo.Desenhavel;

/**
 * Representa um texto posicionável na tela.
 */
public class Texto implements Desenhavel {

    public String linha;
    protected Vector2 posicao;
    protected int espaco = 2;

    protected float tamanho;
    protected final Font fonte;
    protected final Color cor;

    public Texto(String linha, float tamanho, Vector2 posicao, Color cor) {
        this.linha = linha;
        this.posicao = posicao;
        this.cor = cor;
        this.fonte = Raylib.GetFontDefault();
        this.tamanho = arredondarFonte(tamanho);
    }

    /**
     * Aplica um novo espaçamento ao texto.
     *
     * @param novoEspaco O novo espaçamento.
     */
    public Texto espaco(int novoEspaco) {
        this.espaco = novoEspaco;
        return this;
    }

    /**
     * Aplica um novo tamanho ao texto.
     *
     * @param novoTamanho O novo tamanho do texto.
     * @return Este texto com o tamanho atualizado.
     */
    public Texto tamanho(float novoTamanho) {
        this.tamanho = arredondarFonte(novoTamanho);
        return this;
    }

    private float arredondarFonte(float tamanhoDesejado) {
        float tamanhoBase = fonte.baseSize();
        return (float) Math.ceil(tamanhoDesejado / tamanhoBase) * tamanhoBase;
    }

    @Override
    public void desenhar() {
        Raylib.Vector2 tamanhoTexto = Geral.divideVetor(
            Raylib.MeasureTextEx(fonte, linha, tamanho, espaco),
            2
        );

        Raylib.DrawTextEx(
            fonte,
            linha,
            Raylib.Vector2Subtract(posicao, tamanhoTexto),
            tamanho,
            espaco,
            cor
        );
    }
}
