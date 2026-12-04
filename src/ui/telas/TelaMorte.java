package ui.telas;

import com.raylib.Raylib;
import com.raylib.Raylib.Vector2;
import core.Jogo;
import core.mapa.Cenario;
import core.sprites.FolhaSprite;
import java.text.NumberFormat;
import java.util.Locale;
import ui.componentes.Placa;
import ui.componentes.Quadro;
import ui.telas.base.Tela;
import ui.telas.base.TipoTela;
import utils.Ciclador;

/**
 * Representa o menu de fim de partida.
 */
public final class TelaMorte extends Tela {

    private final FolhaSprite texturaTerra = new FolhaSprite("chao/terra");
    private final NumberFormat formatadorPontuacao =
        NumberFormat.getIntegerInstance(Locale.forLanguageTag("pt-BR"));
    private final Vector2 centro = new Vector2()
        .x(Jogo.LARGURA / 2)
        .y(Jogo.ALTURA / 2);

    private Quadro quadroPrincipal = new Quadro(
        centro,
        new Vector2().x(800).y(600),
        true
    );

    private Placa placaPrincipal = new Placa(
        "- Fim de Jogo -",
        new Vector2().x(centro.x()).y(centro.y() - 210),
        new Vector2().x(600).y(80),
        true
    );

    private Placa placaPontos = new Placa(
        "<Pontuação>",
        new Vector2().x(centro.x()).y(centro.y() - 28),
        new Vector2().x(720).y(64),
        true
    );

    private Ciclador cicloBotao = new Ciclador(0, 0, 1);
    private Placa[] botoes = new Placa[] {
        new Placa(
            "Recomeçar",
            new Vector2().x(centro.x()).y(Jogo.ALTURA - 230),
            new Vector2().x(300).y(50),
            true
        ),
        new Placa(
            "Menu",
            new Vector2().x(centro.x()).y(Jogo.ALTURA - 150),
            new Vector2().x(300).y(50),
            true
        ),
    };

    public TelaMorte(Jogo jogo) {
        super(jogo);
        quadroPrincipal.definirTexturaFundo(new FolhaSprite("chao/pedra"));
        placaPrincipal.texto().tamanho(40);
        placaPontos.texto().tamanho(28);
    }

    @Override
    public void focar() {
        cicloBotao.atual = 0;
        int pontuacao = jogo.partida().jogador.pontuador.pontuacaoAtual();
        placaPontos.definirTexto(
            pontuacao > 0
                ? String.format(
                      "Você fez %s pontos!",
                      formatadorPontuacao.format(pontuacao)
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
        Cenario.desenharTextura(texturaTerra);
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
