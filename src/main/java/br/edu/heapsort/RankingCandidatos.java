package br.edu.heapsort;

import java.io.*;
import java.util.*;

/** Ranking de candidatos ordenado por Heapsort. */
public final class RankingCandidatos {
    private RankingCandidatos() {}
    private static final Comparator<Candidato> RANKING = (a,b) -> {
        int c = Double.compare(a.nota(), b.nota());
        if (c != 0) return c;
        c = Integer.compare(a.experiencia(), b.experiencia());
        if (c != 0) return c;
        return Integer.compare(b.id(), a.id());
    };

    /** Ordena do melhor para o pior em O(n log n), in-place. */
    public static void heapsort(Candidato[] a) {
        for (int i = a.length / 2 - 1; i >= 0; i--) siftDown(a, i, a.length);
        for (int fim = a.length - 1; fim > 0; fim--) {
            trocar(a, 0, fim); siftDown(a, 0, fim);
        }
    }
    private static void siftDown(Candidato[] a, int r, int n) {
        while (2*r+1 < n) {
            int f=2*r+1, d=f+1;
            if (d<n && RANKING.compare(a[d],a[f])<0) f=d;
            if (RANKING.compare(a[f],a[r])>=0) return;
            trocar(a,r,f); r=f;
        }
    }
    private static void trocar(Candidato[] a,int i,int j){ Candidato t=a[i];a[i]=a[j];a[j]=t; }

    public static void main(String[] args) throws IOException {
        Locale.setDefault(Locale.US);
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        String h=next(br); if(h==null)return; StringTokenizer st=new StringTokenizer(h);
        if(st.countTokens()!=2) throw new IllegalArgumentException("A primeira linha deve conter N e K.");
        int n=Integer.parseInt(st.nextToken()), k=Integer.parseInt(st.nextToken());
        if(n<0||k<0||k>n) throw new IllegalArgumentException("É necessário 0 <= K <= N.");
        Candidato[] a=new Candidato[n];
        for(int i=0;i<n;i++){ st=new StringTokenizer(next(br)); if(st.countTokens()!=4) throw new IllegalArgumentException("Cada candidato deve ter id nome nota experiencia.");
            int id=Integer.parseInt(st.nextToken()); String nome=st.nextToken(); double nota=Double.parseDouble(st.nextToken()); int exp=Integer.parseInt(st.nextToken());
            if(!Double.isFinite(nota)||exp<0) throw new IllegalArgumentException("Nota inválida ou experiência negativa."); a[i]=new Candidato(id,nome,nota,exp); }
        heapsort(a); StringBuilder out=new StringBuilder("SELECIONADOS\n");
        for(int i=0;i<k;i++){ Candidato c=a[i]; out.append(i+1).append(") ").append(c.id()).append(" " ).append(c.nome()).append(" " ).append(String.format(Locale.US,"%.2f",c.nota())).append(" " ).append(c.experiencia()).append(" anos\n"); }
        out.append(k>0 ? "NOTA_DE_CORTE "+String.format(Locale.US,"%.2f",a[k-1].nota())+"\n" : "NOTA_DE_CORTE INEXISTENTE\n"); System.out.print(out);
    }
    private static String next(BufferedReader br)throws IOException{ String s; while((s=br.readLine())!=null){s=s.trim(); if(!s.isEmpty()&&!s.startsWith("#"))return s;} return null;}
    public record Candidato(int id,String nome,double nota,int experiencia){ public Candidato{if(nome==null||nome.isBlank())throw new IllegalArgumentException("Nome inválido");} }
}
