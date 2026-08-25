# Joana e o Sorteio — JUnit 6 + Maven

Solução do problema **BeeCrowd 2381 - Call List** ("Joana e o Sorteio"), com suíte de testes automatizados usando **JUnit 6 (Jupiter)**.

Status: **Accepted** ✅

## Evidências

**Resultado dos testes com JUnit 6 (`mvn test`):**

![Testes JUnit 6 passando](Captura%20de%20tela%202026-08-25%20171612.png)

**Submissão aceita no BeeCrowd (problema 2381 - Call List):**

![Accepted no BeeCrowd 2381](Captura%20de%20tela%202026-08-25%20171259.png)

## Enunciado (resumo)

Tia Joana tem N alunos numerados de 1 a N em ordem alfabética. Um número K é sorteado
(1 ≤ K ≤ N). O programa deve imprimir o nome do aluno que ocupa a posição K quando os
nomes são colocados em ordem alfabética.

## Estrutura

```
src/main/java/br/com/beecrowd/
├── Main.java              # lê a entrada padrão e imprime o vencedor
└── ChamadaEscolar.java    # classe auxiliar com a lógica de negócio

src/test/java/br/com/beecrowd/
└── ChamadaEscolarTest.java  # testes JUnit 6 (DisplayName, BeforeEach, ParameterizedTest)
```

## Recursos de JUnit explorados

- **`@DisplayName`**: nomes legíveis para a classe de teste, nested classes e métodos.
- **`@BeforeEach`**: recria a instância de `ChamadaEscolar` antes de cada teste, garantindo isolamento.
- **`@ParameterizedTest` + `@MethodSource`**: roda o mesmo teste para vários casos do
  enunciado (N alunos, K sorteado, vencedor esperado).
- **`@ParameterizedTest` + `@CsvSource`**: testa valores inválidos de K (fora do intervalo [1, N]).
- **`@Nested`**: agrupa os testes por comportamento (montar chamada / sortear vencedor).

## Como rodar os testes

```bash
mvn test
```

## Como rodar o programa

```bash
mvn package
echo "4 1
joao
ana
carlos
bruna" | java -jar target/joana-sorteio.jar
# saída: ana
```

## Requisitos

- Java 17+
- Maven 3.8+ (usa JUnit 6, que requer Surefire 3.5.5+)
