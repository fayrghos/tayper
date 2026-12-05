# Tayper

Um jogo de digitação escrito utilizando a linguagem Java 25 em conjunto com a biblioteca Raylib para a disciplina de Projeto e Design de Interfaces.

![Banner](./assets/misc/banner.png)

## Navegação

O jogo é feito para funcionar exclusivamente no teclado, sem nenhuma utilização de mouses ou controles de videogame. A navegação pelos menus é feita utilizando as setas do teclado, enquanto durante a partida, é feita utilizando todas as letras do teclado.

## Estrutura

- `src/`: Contém o código do programa.
  - `core/`: Contém códigos responsáveis pela lógica principal.
  - `utils/`: Contém funções de uso geral para a utilização pelo programa.
  - `ui/`: Contém componentes responsáveis pela interface gráfica.

## Compilando

Para compilar o jogo, basta apenas ter o [OpenJDK](https://openjdk.org/) 25+ instalado em sua máquina. O projeto utiliza um [Gradle Wrapper](https://docs.gradle.org/current/userguide/gradle_wrapper.html) embutido para para auxiliar no build, bastando apenas chamar seu script.

```sh
./gradlew run
```
