package ui.conjuntos;

import com.raylib.Colors;
import com.raylib.Raylib.Vector2;
import core.Jogo;
import core.entidades.Jogador;
import core.mecanicas.Digitador;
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
    private final Placa placaVida;
    private final Placa placaPontuacao;
    private final Placa placaSequencia;

    /**
     * Cria uma nova instância de barra de status.
     *
     * @param jogador O jogador.
     * @param digitador O digitador do jogo.
     */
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
        this.placaBarra.definirCorFundo(Colors.DARKGRAY);

        this.placaVida = new Placa(
            "",
            new Vector2().x(150).y(centroY - 43),
            new Vector2().x(190).y(44),
            true
        );

        this.placaPontuacao = new Placa(
            "",
            new Vector2().x(150).y(centroY + 43),
            new Vector2().x(190).y(44),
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

        placaVida.definirTexto(String.format("%d HP", jogador.vida()));
        placaPontuacao.definirTexto(
            String.format("%d pts", jogador.pontuador.pontuacaoAtual())
        );
        placaSequencia.definirTexto(
            String.format("x%d", jogador.pontuador.sequenciaAtual())
        );

        placaVida.desenhar();
        placaPontuacao.desenhar();
        placaSequencia.desenhar();
        digitador.desenhar();
    }
}
