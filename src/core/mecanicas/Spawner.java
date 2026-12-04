package core.mecanicas;

import com.raylib.Raylib.Vector2;
import core.entidades.Inimigo;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import utils.Geral;

/**
 * Controla o ritmo e a criação de inimigos durante a partida.
 */
public final class Spawner {

    private static final float INTERVALO_SPAWN_MAXIMO = 4f;
    private static final float INTERVALO_SPAWN_MINIMO = 2f;
    private static final int ABATES_PARA_MAXIMO = 85;

    private static final List<String> PALAVRAS = List.of(
        "Andar",
        "Baixar",
        "Correr",
        "Pular",
        "Saltar",
        "Lutar",
        "Atacar",
        "Defender",
        "Esquivar",
        "Buscar",
        "Caçar",
        "Vencer",
        "Perseguir",
        "Avançar",
        "Recuar",
        "Girar",
        "Parar",
        "Gritar",
        "Morder",
        "Bater",
        "Ajudar",
        "Alcançar",
        "Beber",
        "Caminhar",
        "Cantar",
        "Carregar",
        "Comer",
        "Conquistar",
        "Desviar",
        "Dormir",
        "Escrever",
        "Fugir",
        "Jogar",
        "Lançar",
        "Ler",
        "Nadar",
        "Observar",
        "Ouvir",
        "Pensar",
        "Proteger",
        "Quebrar",
        "Responder",
        "Subir",
        "Voar",
        "Abraçar",
        "Acordar",
        "Agradecer",
        "Amar",
        "Aprender",
        "Brincar",
        "Cuidar",
        "Dançar",
        "Desenhar",
        "Ensinar",
        "Estudar",
        "Imaginar",
        "Lavar",
        "Limpar",
        "Plantar",
        "Sorrir",
        "Aventura",
        "Amizade",
        "Animal",
        "Areia",
        "Árvore",
        "Bicicleta",
        "Barco",
        "Biscoito",
        "Bola",
        "Boneca",
        "Brinquedo",
        "Caderno",
        "Cachorro",
        "Cavalo",
        "Cenoura",
        "Chuva",
        "Coelho",
        "Coração",
        "Estrela",
        "Família",
        "Fazenda",
        "Floresta",
        "Fruta",
        "Girassol",
        "Janela",
        "Jardim",
        "Leitura",
        "Livro",
        "Abelha",
        "Algodão",
        "Almofada",
        "Amigo",
        "Bandeira",
        "Banana",
        "Biblioteca",
        "Borracha",
        "Borboleta",
        "Cachoeira",
        "Camiseta",
        "Canção",
        "Carinho",
        "Castelo",
        "Chapéu",
        "Chocolate",
        "Colher",
        "Concha",
        "Copo",
        "Coruja",
        "Deserto",
        "Doce",
        "Elefante",
        "Escada",
        "Espelho",
        "Feijão",
        "Foguete",
        "Formiga",
        "Girafa",
        "Guitarra"
    );

    private static final List<Vector2> POSICOES_SPAWN = List.of(
        Geral.obterCentroTile(1, 1),
        Geral.obterCentroTile(1, 4),
        Geral.obterCentroTile(1, 7),
        Geral.obterCentroTile(19, 1),
        Geral.obterCentroTile(19, 4),
        Geral.obterCentroTile(19, 7)
    );

    private int abates;
    private final Random aleatorio = new Random();

    private float chanceSpawnDuplo = 0.1f;
    private float tempoDesdeSpawn;
    private float tempoInibido;

    /**
     * Atualiza o cronômetro e cria inimigos quando chega o próximo spawn.
     *
     * @param tempoDecorrido O tempo decorrido desde a atualização anterior.
     * @return Os inimigos criados nesta atualização, se houver.
     */
    public List<Inimigo> atualizar(float tempoDecorrido) {
        if (tempoInibido > 0) {
            tempoInibido = Math.max(0, tempoInibido - tempoDecorrido);
            return List.of();
        }

        tempoDesdeSpawn += tempoDecorrido;

        float progresso = Math.min((float) abates / ABATES_PARA_MAXIMO, 1);
        float intervaloSpawn =
            INTERVALO_SPAWN_MAXIMO -
            (INTERVALO_SPAWN_MAXIMO - INTERVALO_SPAWN_MINIMO) * progresso;

        if (tempoDesdeSpawn < intervaloSpawn) {
            return List.of();
        }

        tempoDesdeSpawn -= intervaloSpawn;
        return criarInimigos();
    }

    /**
     * Bloqueia o surgimento de inimigos pelo tempo informado, renovando o prazo.
     *
     * @param duracao O tempo durante o qual novos inimigos não surgirão.
     */
    public void inibirPor(float duracao) {
        tempoInibido = Math.max(tempoInibido, duracao);
    }

    /**
     * Registra um abate para avançar a progressão de surgimento.
     */
    public void registrarAbate() {
        abates++;

        if (abates <= ABATES_PARA_MAXIMO) {
            int abatesRestantes = ABATES_PARA_MAXIMO - abates + 1;
            chanceSpawnDuplo += (0.6f - chanceSpawnDuplo) / abatesRestantes;
        }
    }

    /**
     * Cria um inimigo e, conforme a chance atual, um segundo inimigo.
     *
     * @return A lista de inimigos criados.
     */
    private List<Inimigo> criarInimigos() {
        int primeiroSpawn = aleatorio.nextInt(POSICOES_SPAWN.size());
        List<Inimigo> novosInimigos = new ArrayList<>();
        novosInimigos.add(criarInimigo(primeiroSpawn));

        if (aleatorio.nextFloat() < chanceSpawnDuplo) {
            int segundoSpawn = aleatorio.nextInt(POSICOES_SPAWN.size() - 1);
            if (segundoSpawn >= primeiroSpawn) {
                segundoSpawn++;
            }
            novosInimigos.add(criarInimigo(segundoSpawn));
        }

        return novosInimigos;
    }

    /**
     * Cria um inimigo no ponto indicado com uma palavra escolhida.
     *
     * @param indiceSpawn O índice do ponto de surgimento.
     * @return O inimigo criado.
     */
    private Inimigo criarInimigo(int indiceSpawn) {
        String palavra = PALAVRAS.get(aleatorio.nextInt(PALAVRAS.size()));
        return new Inimigo(POSICOES_SPAWN.get(indiceSpawn), palavra);
    }
}
