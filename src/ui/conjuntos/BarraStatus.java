package ui.conjuntos;

import com.raylib.Raylib.Vector2;
import core.Jogo;
import core.entidades.Jogador;
import core.mecanicas.Digitador;
import core.sprites.FolhaSprite;
import ui.componentes.Placa;
import utils.fluxo.Desenhavel;

/**
 * Representa a barra que contém as informações cruciais para o jogador.
 */
public final class BarraStatus implements Desenhavel {

    public static final int ALTURA = 180;

    private Jogador jogador;
    private Digitador digitador;
    private final Placa placaBarra;
    private final Placa placaPontuacao;
    private final Placa placaSequencia;

    public BarraStatus(Jogador jogador, Digitador digitador) {
        this.jogador = jogador;
        this.digitador = digitador;

        float centroY = Jogo.ALTURA - ALTURA / 2f;

        this.placaBarra = new Placa(
            "",
            new Vector2().x(Jogo.LARGURA / 2f).y(centroY),
            new Vector2().x(Jogo.LARGURA - 10).y(ALTURA - 10),
            true
        );
        this.placaBarra.definirTexturaFundo(
            new FolhaSprite("decoracoes/metal")
        );

        this.placaPontuacao = new Placa(
            "",
            new Vector2().x(150).y(centroY),
            new Vector2().x(180).y(58),
            true
        );

        this.placaSequencia = new Placa(
            "",
            new Vector2().x(Jogo.LARGURA - 150).y(centroY),
            new Vector2().x(180).y(58),
            true
        );
    }

    @Override
    public void desenhar() {
        placaBarra.desenhar();

        placaPontuacao.definirTexto(
            String.format("%d pts", jogador.pontuador.pontuacaoAtual())
        );
        placaSequencia.definirTexto(
            String.format("x%d", jogador.pontuador.sequenciaAtual())
        );

        placaPontuacao.desenhar();
        placaSequencia.desenhar();
        digitador.desenhar();
    }

    public void desenharMinimo() {
        placaBarra.desenhar();
    }
}
