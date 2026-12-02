package core.entidades;

import com.raylib.Raylib.Vector2;
import core.sprites.FolhaSprite;
import utils.fluxo.Atualizavel;
import utils.fluxo.Desenhavel;

/**
 * Representa uma base para todas as entidades do jogo.
 */
public abstract class Entidade implements Atualizavel, Desenhavel {

    public Vector2 posicao;
    public Vector2 preenchimento = new Vector2().x(64).y(64);

    protected int vida;
    protected boolean ativo = true;
    protected int dano = 1;

    protected FolhaSprite sprites;

    public Entidade(int vida, Vector2 posicao, FolhaSprite sprites) {
        this.vida = vida;
        this.posicao = posicao;
        this.sprites = sprites;
    }

    /**
     * Retorna a vida atual da unidade.
     *
     * @return A vida atual.
     */
    public int vida() {
        return this.vida;
    }

    /**
     * Causa dano em uma entidade.
     *
     * @param entidade A entidade que receberá o dano.
     */
    public void causarDano(Entidade entidade) {
        entidade.receberDano(dano);
    }

    /**
     * Causa dano na própria entidade, se possível.
     *
     * @param dano O dano a ser causado.
     */
    public void receberDano(int dano) {
        if (dano < 1) {
            return;
        }

        vida -= dano;

        if (vida < 1) {
            desativar();
        }
    }

    /**
     * Verifica se a unidade está ativa.
     */
    public boolean ativa() {
        return this.ativo;
    }

    /**
     * Desativa a unidade.
     */
    public void desativar() {
        ativo = false;
    }

    @Override
    public void desenhar() {
        sprites.desenhar(posicao);
    }
}
