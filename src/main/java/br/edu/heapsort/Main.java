package br.edu.heapsort;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Locale;
import java.util.ArrayList;
import java.util.List;

/**
 * Programa principal: lê a entrada, ordena por mérito (Heapsort) e imprime
 * os K melhores alunos com a nota de corte.
 */
public final class Main {

    public static void main(String[] args) throws IOException {
        Locale.setDefault(Locale.US); // garante ponto decimal na saída
        Path entrada = args.length > 0
            ? Path.of(args[0])
            : Path.of("examples/entrada-ranking.txt");

        List<String> linhas = Files.readAllLines(entrada, StandardCharsets.UTF_8);
        String[] cabecalho = linhas.get(0).trim().split("\\s+");
        int n = Integer.parseInt(cabecalho[0]);
        int k = Integer.parseInt(cabecalho[1]);

        List<Aluno> alunos = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            String[] partes = linhas.get(i).trim().split("\\s+", 4);
            alunos.add(new Aluno(
                Integer.parseInt(partes[0]),
                partes[1],
                Double.parseDouble(partes[2]),
                Integer.parseInt(partes[3])));
        }

        HeapSort.sort(alunos, Aluno.MERITO);

        System.out.println("SELECIONADOS");
        for (int i = 0; i < k; i++) {
            Aluno a = alunos.get(i);
            System.out.printf("%d) %d %s %.2f %d anos%n",
                i + 1, a.matricula, a.nome, a.media, a.tempoCasa);
        }
        System.out.printf("NOTA_DE_CORTE %.2f%n", alunos.get(k - 1).media);
    }
}
