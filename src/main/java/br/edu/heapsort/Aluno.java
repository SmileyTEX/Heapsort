package br.edu.heapsort;

import java.util.Comparator;

/**
 * Modelo do aluno usado no problema de ranking.
 * "media" é a média final e "tempoCasa" é a antiguidade em anos.
 */
public class Aluno {
    final int matricula;
    final String nome;
    final double media;
    final int tempoCasa;

    public Aluno(int matricula, String nome, double media, int tempoCasa) {
        this.matricula = matricula;
        this.nome = nome;
        this.media = media;
        this.tempoCasa = tempoCasa;
    }

    /** Maior média primeiro; em empate, aluno mais antigo (mais anos) primeiro. */
    public static final Comparator<Aluno> MERITO =
        Comparator.comparingDouble((Aluno a) -> a.media).reversed()
                  .thenComparing(Comparator.comparingInt((Aluno a) -> a.tempoCasa).reversed());

    @Override
    public String toString() {
        return String.format("%d %s %.2f %d anos", matricula, nome, media, tempoCasa);
    }
}
