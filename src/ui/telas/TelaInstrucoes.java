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

/**
 * Representa a tela de instruções do jogo.
 */
public final class TelaInstrucoes extends Tela {

    private final FolhaSprite texturaTerra = new FolhaSprite("chao/terra");

    private final Quadro painelPrincipal;
    private final Placa placaTitulo;
    private final Placa[] instrucoes;
    private final Placa placaVoltar;

    public TelaInstrucoes(Jogo jogo) {
        super(jogo);

        Vector2 centro = new Vector2().x(Jogo.LARGURA / 2).y(Jogo.ALTURA / 2);

        this.painelPrincipal = new Quadro(
            centro,
            new Vector2().x(800).y(600),
            true
        );
        this.painelPrincipal.definirTexturaFundo(new FolhaSprite("chao/pedra"));

        this.placaTitulo = new Placa(
            "- Como Jogar -",
            new Vector2().x(centro.x()).y(centro.y() - 210),
            new Vector2().x(600).y(80),
            true
        );
        this.placaTitulo.texto().tamanho(40);

        this.instrucoes = new Placa[] {
            criarPlaca(
                "Digite a palavra acima do inimigo para atacá-lo.",
                centro,
                -100
            ),
            criarPlaca("Acertos em sequência aumentam seu combo.", centro, -20),
            criarPlaca("Pressione Enter para confirmar.", centro, 60),
            criarPlaca("Pressione Ctrl + Apagar para limpar.", centro, 140),
        };

        this.placaVoltar = new Placa(
            "Voltar",
            new Vector2().x(centro.x()).y(Jogo.ALTURA - 150),
            new Vector2().x(300).y(50),
            true
        );
    }

    @Override
    public void atualizar() {
        if (Raylib.IsKeyPressed(Raylib.KEY_ENTER)) {
            jogo.mudarTela(TipoTela.INICIAL);
        }
    }

    @Override
    public void desenhar() {
        Cenario.desenharTextura(texturaTerra);
        painelPrincipal.desenhar();
        placaTitulo.desenhar();

        for (Placa instrucao : instrucoes) {
            instrucao.desenhar();
        }
        placaVoltar.desenhar();
        placaVoltar.desenharSeletores();
    }

    private Placa criarPlaca(
        String texto,
        Vector2 centro,
        float deslocamentoY
    ) {
        Placa placa = new Placa(
            texto,
            new Vector2().x(centro.x()).y(centro.y() + deslocamentoY),
            new Vector2().x(720).y(64),
            true
        );
        placa.texto().tamanho(28);
        return placa;
    }
}
