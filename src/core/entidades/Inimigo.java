package core.entidades;

import com.raylib.Raylib;
import com.raylib.Raylib.Vector2;
import core.sprites.FolhaSprite;
import ui.componentes.Placa;

/**
 * Representa um inimigo no jogo
 */
public class Inimigo extends Entidade {

    private static final float VELOCIDADE = 48;

    public String palavraChave;
    private Placa caixaPalavra;

    public Inimigo(Vector2 posicao, String palavraChave) {
        super(1, posicao, new FolhaSprite("zumbi"));
        this.palavraChave = palavraChave;
        this.caixaPalavra = new Placa(
            palavraChave,
            Raylib.Vector2Subtract(posicao, new Vector2().y(64)),
            new Vector2().x(128).y(32),
            true
        );
    }

    /**
     * Testa se a palavra inserida é igual a palavra do inimigo.
     *
     * @return Se as palavras coincidem.
     */
    public boolean testarPalavra(String palavra) {
        return palavraChave.equals(palavra);
    }

    public void moverEmDirecao(Vector2 destino, float tempoDecorrido) {
        if (!ativo) {
            return;
        }

        Vector2 novaPosicao = Raylib.Vector2MoveTowards(
            posicao,
            destino,
            VELOCIDADE * tempoDecorrido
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

        sprites.desenhar((int) Raylib.GetTime() % 3, posicao);
        caixaPalavra.desenhar();
    }
}
