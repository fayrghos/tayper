package ui.telas;

import com.raylib.Raylib;
import com.raylib.Raylib.Vector2;
import core.Jogo;
import core.mapa.Cenario;
import core.sprites.FolhaSprite;
import ui.componentes.Placa;
import ui.componentes.Quadro;
import ui.telas.base.Tela;
import ui.telas.base.TipoTela;
import utils.Ciclador;

/**
 * Representa o menu de fim de partida.
 */
public final class TelaMorte extends Tela {

    private Quadro quadroPrincipal = new Quadro(
        new Vector2().x(Jogo.LARGURA / 2).y(Jogo.ALTURA / 2),
        new Vector2().x(640).y(448),
        true
    );

    private Placa placaPrincipal = new Placa(
        "- Fim de Jogo -",
        new Vector2().x(Jogo.LARGURA / 2).y(quadroPrincipal.posicao().y() + 64),
        new Vector2().x(320).y(64),
        true
    );

    private Placa placaPontos = new Placa(
        "<Pontuação>",
        new Vector2()
            .x(Jogo.LARGURA / 2)
            .y(quadroPrincipal.posicao().y() + 192),
        new Vector2().x(512).y(64),
        true
    );

    private Ciclador cicloBotao = new Ciclador(0, 0, 1);
    private Placa[] botoes = new Placa[] {
        new Placa(
            "Recomeçar",
            new Vector2()
                .x(Jogo.LARGURA / 2)
                .y(
                    quadroPrincipal.posicao().y() +
                        quadroPrincipal.tamanho().y() -
                        128
                ),
            new Vector2().x(192).y(40),
            true
        ),
        new Placa(
            "Menu",
            new Vector2()
                .x(Jogo.LARGURA / 2)
                .y(
                    quadroPrincipal.posicao().y() +
                        quadroPrincipal.tamanho().y() -
                        64
                ),
            new Vector2().x(192).y(40),
            true
        ),
    };

    public TelaMorte(Jogo jogo) {
        super(jogo);
        quadroPrincipal.definirTexturaFundo(
            new FolhaSprite("decoracoes/metal")
        );
        placaPrincipal.texto().tamanho(32);
    }

    @Override
    public void focar() {
        cicloBotao.atual = 0;
        placaPontos.definirTexto(
            jogo.partida().jogador.pontuador.pontuacaoAtual() > 0
                ? String.format(
                      "Você fez %d pontos!",
                      jogo.partida().jogador.pontuador.pontuacaoAtual()
                  )
                : "Você não fez nenhum ponto."
        );
    }

    @Override
    public void atualizar() {
        if (Raylib.IsKeyPressed(Raylib.KEY_DOWN)) {
            cicloBotao.incrementar(+1);
        }

        if (Raylib.IsKeyPressed(Raylib.KEY_UP)) {
            cicloBotao.incrementar(-1);
        }

        if (Raylib.IsKeyPressed(Raylib.KEY_ENTER)) {
            switch (cicloBotao.atual) {
                case 0 -> jogo.mudarTela(TipoTela.PARTIDA);
                case 1 -> jogo.mudarTela(TipoTela.INICIAL);
            }
        }
    }

    @Override
    public void desenhar() {
        Cenario.desenharTextura(Cenario.SPRITES.get("chao/terra"));
        quadroPrincipal.desenhar();
        placaPrincipal.desenhar();
        placaPontos.desenhar();

        for (int i = 0; i < botoes.length; i++) {
            botoes[i].desenhar();

            if (cicloBotao.atual == i) {
                botoes[i].desenharSeletores();
            }
        }
    }
}
