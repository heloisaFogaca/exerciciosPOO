# Exercícios de Introdução à Programação em Java

Primeiros exercícios de Java: variáveis, tipos, entrada de dados com `Scanner`, operações matemáticas e laços.

## Tecnologias

![Java](https://img.shields.io/badge/Java-ED8B00?logo=openjdk&logoColor=white)

## Exercícios

| Classe | O que faz |
| --- | --- |
| `BalancoMensal` | Soma os gastos de um trimestre e calcula a média mensal |
| `MediaMat` | Lê o nome e as notas de um aluno e calcula a média |
| `Nomes` | Lê um valor e troca o conteúdo entre duas variáveis |
| `Tabuada` | Mostra a tabuada de um número digitado |
| `Temperatura` | Converte Celsius para Fahrenheit, Kelvin, Réaumur e Rankine |
| `Volume` | Calcula o volume de uma lata de óleo a partir do raio e da altura |

## Como rodar

Pré-requisito: Java 17 ou superior.

```bash
cd src
javac *.java
java Tabuada
```

Troque `Tabuada` pelo exercício que quiser executar.

## Testes

As conversões de temperatura, o volume e a média têm testes com **JUnit 4** na pasta `test/`.

No IntelliJ: marque a pasta `test` como *Test Sources Root*, adicione o JUnit 4 ao projeto e rode com o botão de play.

Pelo terminal, com os jars `junit-4.13.2.jar` e `hamcrest-core-1.3.jar` na pasta `lib/`:

```bash
javac -cp "lib/*" -d build src/*.java test/*.java
java -cp "build:lib/*" org.junit.runner.JUnitCore ExerciciosTest
```

---

Desenvolvido por [Heloísa Fogaça](https://github.com/heloisaFogaca).
