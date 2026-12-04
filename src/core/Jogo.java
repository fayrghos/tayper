package core;

import com.raylib.Raylib;
import java.util.Map;
import ui.telas.TelaInicial;
import ui.telas.TelaInstrucoes;
import ui.telas.TelaMorte;
import ui.telas.TelaPartida;
import ui.telas.base.Tela;
import ui.telas.base.TipoTela;
import utils.Geral;
import utils.fluxo.Atualizavel;
import utils.fluxo.Desenhavel;

/**
 * O orquestrador principal do jogo.
 */
public final class Jogo implements Atualizavel, Desenhavel {

    public static final int LARGURA = 1344;
    public static final int ALTURA = 756;

    private boolean rodando = true;
    private Map<TipoTela, Tela> telas;

    private Tela telaAtual;

    private Partida partidaAtiva;

    public Jogo() {
        this.telas = Map.of(
            TipoTela.INICIAL,
            new TelaInicial(this),
            TipoTela.PARTIDA,
            new TelaPartida(this),
            TipoTela.CREDITOS,
            new TelaInstrucoes(this),
            TipoTela.MORTE,
            new TelaMorte(this)
        );
        this.telaAtual = telas.get(TipoTela.INICIAL);

        try (
            var icone = Geral.processarIcone(
                Raylib.LoadImage("assets/misc/icone.png")
            )
        ) {
            Raylib.SetWindowIcon(icone);
        }
    }

    /**
     * Atualiza todo o estado do jogo.
     */
    public void atualizar() {
        telaAtual.atualizar();
    }

    /**
     * Redesenha toda a tela do jogo.
     */
    public void desenhar() {
        telaAtual.desenhar();
    }

    /**
     * Fecha o jogo.
     */
    public void encerrar() {
        rodando = false;
    }

    /**
     * Inicia uma nova partida.
     */
    public void iniciarPartida() {
        this.partidaAtiva = new Partida();
    }

    /**
     * Alterna para outra Tela cadastrada na instância do jogo.
     *
     * @param tela A tela de destino.
     */
    public void mudarTela(TipoTela tela) {
        telaAtual.desfocar();
        telaAtual = telas.get(tela);
        telaAtual.focar();
    }

    /**
     * Obtém a partida ativa.

     * @return A partida em andamento
     */
    public Partida partida() {
        return this.partidaAtiva;
    }

    /**
     * Verifica se o jogo deve continuar rodando.
     *
     * @return O estado atual do jogo.
     */
    public boolean rodando() {
        return !Raylib.WindowShouldClose() && rodando;
    }
}
