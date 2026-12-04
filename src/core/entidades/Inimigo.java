package core.entidades;

import com.raylib.Raylib;
import com.raylib.Raylib.Vector2;
import core.sprites.FolhaSprite;
import java.util.Random;
import ui.componentes.Placa;

/**
 * Representa um zumbi.
 */
public class Inimigo extends Entidade {

    private static final float FATOR_LENTIDAO = 0.5f;

    private float velocidade = 48;
    private float tempoLentidao;

    private static final String[] SPRITES = {
        "entidades/zumbi_a",
        "entidades/zumbi_b",
        "entidades/zumbi_c",
        "entidades/zumbi_d",
    };

    public String palavraChave;
    private Placa caixaPalavra;

    public Inimigo(Vector2 posicao, String palavraChave) {
        super(
            1,
            posicao,
            new FolhaSprite(SPRITES[new Random().nextInt(SPRITES.length)])
        );
        this.palavraChave = palavraChave;
        this.velocidade -= palavraChave.length() * 1f;
        float larguraTexto = Raylib.MeasureTextEx(
            Raylib.GetFontDefault(),
            palavraChave,
            30f,
            2
        ).x();
        this.caixaPalavra = new Placa(
            palavraChave,
            Raylib.Vector2Subtract(posicao, new Vector2().y(64)),
            new Vector2().x(larguraTexto + 32).y(40),
            true
        );
    }

    /**
     * Testa se a palavra inserida é igual a palavra do inimigo.
     *
     * @param palavra A palavra digitada pelo jogador.
     * @return Se as palavras coincidem.
     */
    public boolean testarPalavra(String palavra) {
        return palavraChave.equals(palavra);
    }

    /**
     * Aplica ou renova a lentidão sem acumular reduções de velocidade.
     *
     * @param duracao O tempo durante o qual a velocidade será reduzida.
     */
    public void aplicarLentidao(float duracao) {
        tempoLentidao = Math.max(tempoLentidao, duracao);
    }

    /**
     * Move o inimigo e sua placa em direção ao destino.
     *
     * @param destino A posição para a qual o inimigo se move.
     * @param tempoDecorrido O tempo decorrido desde a atualização anterior.
     */
    public void moverEmDirecao(Vector2 destino, float tempoDecorrido) {
        if (!ativo) {
            return;
        }

        float tempoLento = Math.min(tempoDecorrido, tempoLentidao);
        tempoLentidao -= tempoLento;
        float distanciaMovida =
            velocidade * (tempoDecorrido - tempoLento * (1 - FATOR_LENTIDAO));
        Vector2 novaPosicao = Raylib.Vector2MoveTowards(
            posicao,
            destino,
            distanciaMovida
        );

        caixaPalavra.mover(Raylib.Vector2Subtract(novaPosicao, posicao));
        posicao = novaPosicao;
    }

    @Override
    public void atualizar() {}

    @Override
    public void desenhar() {
        if (!ativo) {
            return;
        }

        sprites.desenhar((int) (Raylib.GetTime() * 8) % 3, posicao);
        caixaPalavra.desenhar();
    }
}
