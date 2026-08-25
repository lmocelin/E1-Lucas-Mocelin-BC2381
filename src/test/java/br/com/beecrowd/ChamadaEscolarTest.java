package br.com.beecrowd;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@DisplayName("ChamadaEscolar - problema \"Joana e o Sorteio\"")
class ChamadaEscolarTest {

    private ChamadaEscolar chamadaEscolar;

    // @BeforeEach garante que cada teste comece com uma instancia nova e "limpa"
    @BeforeEach
    @DisplayName("Cria uma nova instancia de ChamadaEscolar antes de cada teste")
    void setUp() {
        chamadaEscolar = new ChamadaEscolar();
    }

    @Nested
    @DisplayName("Ao montar a chamada em ordem alfabetica")
    class MontarChamada {

        @Test
        @DisplayName("Deve ordenar nomes ja embaralhados")
        void deveOrdenarNomesEmbaralhados() {
            List<String> alunos = Arrays.asList("joao", "ana", "carlos", "bruna");

            List<String> chamada = chamadaEscolar.montarChamada(alunos);

            assertEquals(Arrays.asList("ana", "bruna", "carlos", "joao"), chamada);
        }

        @Test
        @DisplayName("Nao deve alterar a lista original passada como argumento")
        void naoDeveAlterarListaOriginal() {
            List<String> alunos = Arrays.asList("joao", "ana", "carlos");

            chamadaEscolar.montarChamada(alunos);

            assertEquals(Arrays.asList("joao", "ana", "carlos"), alunos);
        }

        @Test
        @DisplayName("Deve lancar excecao quando a lista de alunos for nula")
        void deveLancarExcecaoQuandoListaForNula() {
            assertThrows(IllegalArgumentException.class, () -> chamadaEscolar.montarChamada(null));
        }
    }

    @Nested
    @DisplayName("Ao sortear o vencedor")
    class SortearVencedor {

        // Casos de teste programados a partir do enunciado do BeeCrowd:
        // dado um conjunto de N nomes e um K, o vencedor deve ser o K-esimo
        // nome apos ordenar alfabeticamente.
        static Stream<Arguments> casosDeTesteDoEnunciado() {
            return Stream.of(
                Arguments.of(
                    Arrays.asList("joao", "ana", "carlos", "bruna"),
                    1,
                    "ana"
                ),
                Arguments.of(
                    Arrays.asList("joao", "ana", "carlos", "bruna"),
                    4,
                    "joao"
                ),
                Arguments.of(
                    Arrays.asList("joao", "ana", "carlos", "bruna"),
                    3,
                    "carlos"
                ),
                Arguments.of(
                    Arrays.asList("marcos"),
                    1,
                    "marcos"
                ),
                Arguments.of(
                    Arrays.asList("zulmira", "pedro", "ana", "beatriz", "carlos"),
                    2,
                    "beatriz"
                )
            );
        }

        @ParameterizedTest(name = "[{index}] alunos={0}, k={1} -> vencedor={2}")
        @DisplayName("Deve retornar o K-esimo aluno em ordem alfabetica")
        @MethodSource("casosDeTesteDoEnunciado")
        void deveRetornarVencedorCorreto(List<String> alunos, int k, String vencedorEsperado) {
            String vencedor = chamadaEscolar.sortearVencedor(alunos, k);

            assertEquals(vencedorEsperado, vencedor);
        }

        @ParameterizedTest(name = "[{index}] k invalido = {0}")
        @DisplayName("Deve lancar excecao quando K estiver fora do intervalo [1, N]")
        @CsvSource({"0", "-1", "5"})
        void deveLancarExcecaoQuandoKForInvalido(int kInvalido) {
            List<String> alunos = Arrays.asList("joao", "ana", "carlos", "bruna");

            assertThrows(
                IllegalArgumentException.class,
                () -> chamadaEscolar.sortearVencedor(alunos, kInvalido)
            );
        }

        @Test
        @DisplayName("Deve funcionar corretamente quando K = N (ultimo da chamada)")
        void deveFuncionarQuandoKForIgualAN() {
            List<String> alunos = Arrays.asList("bruna", "ana", "carlos");

            String vencedor = chamadaEscolar.sortearVencedor(alunos, 3);

            assertEquals("carlos", vencedor);
        }
    }
}
