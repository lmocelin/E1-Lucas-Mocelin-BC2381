package br.com.beecrowd;

import java.util.ArrayList;
import java.util.List;

/**
 * Classe auxiliar responsavel por resolver o problema "Joana e o Sorteio"
 * (BeeCrowd 2381 - Call List).
 *
 * Regra do problema:
 * - Joana tem N alunos, numerados de 1 a N em ordem alfabetica (a "chamada").
 * - Um numero K (1 <= K <= N) foi sorteado.
 * - O vencedor eh o aluno que ocupa a posicao K na chamada (ordem alfabetica).
 */
public class ChamadaEscolar {

    /**
     * Ordena os nomes dos alunos em ordem alfabetica, simulando a chamada.
     *
     * @param alunos lista de nomes dos alunos (nao pode ser nula)
     * @return nova lista, ordenada alfabeticamente
     */
    public List<String> montarChamada(List<String> alunos) {
        if (alunos == null) {
            throw new IllegalArgumentException("A lista de alunos nao pode ser nula.");
        }

        List<String> chamada = new ArrayList<>(alunos);
        chamada.sort(String::compareTo);
        return chamada;
    }

    /**
     * Determina o nome do aluno vencedor do sorteio.
     *
     * @param alunos lista de nomes dos alunos, em qualquer ordem
     * @param k      posicao sorteada na chamada (1-indexado)
     * @return o nome do aluno vencedor
     */
    public String sortearVencedor(List<String> alunos, int k) {
        List<String> chamada = montarChamada(alunos);

        if (k < 1 || k > chamada.size()) {
            throw new IllegalArgumentException(
                "K deve estar entre 1 e " + chamada.size() + ", mas foi " + k + "."
            );
        }

        return chamada.get(k - 1);
    }
}
