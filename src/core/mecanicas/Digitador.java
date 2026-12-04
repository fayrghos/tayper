package core.mecanicas;

import com.raylib.Colors;
import com.raylib.Raylib;
import core.Jogo;
import ui.componentes.Placa;
import ui.componentes.Texto;
import utils.Geral;
import utils.fluxo.Atualizavel;
import utils.fluxo.Desenhavel;

/**
 * Responsável por processar os comandos de digitação do jogador.
 */
public final class Digitador implements Atualizavel, Desenhavel {

    private static final int TAMANHO_MAX = 12;
    private static final String CHARS_VALIDOS =
        "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ" +
        "çáéíóúâêôãõÇÁÉÍÓÚÂÊÔÃÕ";

    private final Placa placa;

    public Texto texto;
    private Texto textoPausa;
    private final Texto cursor;

    public Digitador() {
        Raylib.Vector2 centro = new Raylib.Vector2()
            .x(Jogo.LARGURA / 2)
            .y(Jogo.ALTURA - 90);

        this.placa = new Placa(
            "",
            centro,
            new Raylib.Vector2().x(820).y(130),
            true
        );

        this.texto = new Texto("", 80f, centro, Colors.BLACK).espaco(10);

        this.cursor = new Texto("_", 80f, centro, Colors.BLACK).espaco(10);

        this.textoPausa = new Texto(
            "- Pausado -",
            80f,
            centro,
            Colors.BLACK
        ).espaco(10);
    }

    @Override
    public void atualizar() {
        int apertada = Raylib.GetCharPressed();

        if (CHARS_VALIDOS.contains(Character.toString(apertada))) {
            adicionarChar((char) apertada);
            return;
        }

        if (Geral.segurandoTecla(Raylib.KEY_BACKSPACE)) {
            if (
                Raylib.IsKeyDown(Raylib.KEY_LEFT_CONTROL) ||
                Raylib.IsKeyDown(Raylib.KEY_RIGHT_CONTROL)
            ) {
                apagarLinha();
                return;
            }

            apagarChar();
            return;
        }
    }

    @Override
    public void desenhar() {
        desenhar(false);
    }

    public void desenhar(boolean pausa) {
        placa.desenhar();

        if (pausa) {
            textoPausa.desenhar();
            return;
        }

        if (texto.linha.isEmpty()) {
            if (Raylib.GetTime() % 1.0 < 0.5) {
                cursor.desenhar();
            }
            return;
        }

        texto.desenhar();
    }

    /**
     * Extrai o texto atual e apaga o que está no campo de digitação.
     *
     * @return O texto que está no campo.
     */
    public String extrairTexto() {
        String copiaLinha = texto.linha;
        apagarLinha();
        return copiaLinha;
    }

    /**
     * Valida e adiciona um novo caractere no campo de texto.
     *
     * @param novoChar O caractere desejado.
     */
    private void adicionarChar(char novoChar) {
        if (texto.linha.length() >= TAMANHO_MAX) {
            return;
        }

        if (texto.linha.length() <= 0) {
            texto.linha += Character.toUpperCase(novoChar);
            return;
        }

        texto.linha += Character.toLowerCase(novoChar);
    }

    /**
     * Apaga um caractere do final do campo de texto.
     */
    private void apagarChar() {
        if (texto.linha.length() > 0) {
            texto.linha = texto.linha.substring(0, texto.linha.length() - 1);
        }
    }

    /**
     * Apaga o campo de texto.
     */
    private void apagarLinha() {
        this.texto.linha = "";
    }
}
