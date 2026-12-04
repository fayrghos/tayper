package ui.telas;

import com.raylib.Raylib;
import core.Jogo;
import ui.telas.base.Tela;
import ui.telas.base.TipoTela;

/**
 * Representa a tela que será exibida durante jogatinas.
 */
public final class TelaPartida extends Tela {

    public TelaPartida(Jogo jogo) {
        super(jogo);
    }

    @Override
    public void focar() {
        jogo.iniciarPartida();
    }

    @Override
    public void desenhar() {
        if (jogo.partida().estaPausada()) {
            jogo.partida().desenharMinimo();

            Raylib.DrawRectangle(
                0,
                0,
                Jogo.LARGURA,
                Jogo.ALTURA,
                Raylib.GetColor(0x00000088)
            );

            jogo.partida().digitador.desenhar(true);

            return;
        }

        jogo.partida().desenhar();
    }

    @Override
    public void atualizar() {
        if (Raylib.IsKeyPressed(Raylib.KEY_ESCAPE)) {
            jogo.partida().alternarPausa();
        }

        if (jogo.partida().estaPausada()) {
            return;
        }

        if (Raylib.IsKeyPressed(Raylib.KEY_RIGHT_SHIFT)) {
            jogo.partida().jogador.receberDano(999);
        }

        jogo.partida().atualizar();

        if (jogo.partida().jogador.vida() < 1) {
            jogo.mudarTela(TipoTela.MORTE);
        }
    }
}
