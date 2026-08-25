package br.com.beecrowd;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Le a entrada padrao e imprime o vencedor do sorteio.
 * BeeCrowd 2381 - Call List ("Joana e o Sorteio").
 */
public class Main {

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            int n = scanner.nextInt();
            int k = scanner.nextInt();

            List<String> alunos = new ArrayList<>();
            for (int i = 0; i < n; i++) {
                alunos.add(scanner.next());
            }

            ChamadaEscolar chamadaEscolar = new ChamadaEscolar();
            String vencedor = chamadaEscolar.sortearVencedor(alunos, k);

            System.out.println(vencedor);
        }
    }
}
