package br.edu.heapsort;

import org.junit.jupiter.api.Test;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

class HeapSortTest {

    @Test
    void ordenaInteirosAleatorios() {
        List<Integer> esperado = new ArrayList<>();
        List<Integer> alvo = new ArrayList<>();
        Random r = new Random(42);
        for (int i = 0; i < 1000; i++) {
            int v = r.nextInt(10000);
            esperado.add(v);
            alvo.add(v);
        }
        Collections.sort(esperado);
        HeapSort.sort(alvo, Integer::compareTo);
        assertEquals(esperado, alvo);
    }

    @Test
    void listaVaziaEUmElemento() {
        List<Integer> vazia = new ArrayList<>();
        HeapSort.sort(vazia, Integer::compareTo);
        assertTrue(vazia.isEmpty());

        List<Integer> um = new ArrayList<>(List.of(7));
        HeapSort.sort(um, Integer::compareTo);
        assertEquals(List.of(7), um);
    }

    @Test
    void desempatePorAntiguidade() {
        List<Aluno> copia = new ArrayList<>(List.of(
            new Aluno(205, "Bruno", 95.0, 1),
            new Aluno(150, "Carla", 95.0, 3),
            new Aluno(450, "Fabio", 95.0, 3),
            new Aluno(101, "Ana", 92.5, 2)));
        HeapSort.sort(copia, Aluno.MERITO);
        assertEquals("Fabio", copia.get(0).nome);
        assertEquals("Carla", copia.get(1).nome);
        assertEquals("Bruno", copia.get(2).nome);
        assertEquals("Ana", copia.get(3).nome);
    }

    @Test
    void crescenteCasoPior() {
        List<Integer> a = new ArrayList<>();
        for (int i = 0; i < 2000; i++) a.add(i);
        List<Integer> esperado = new ArrayList<>(a);
        HeapSort.sort(a, Integer::compareTo);
        assertEquals(esperado, a);
    }
}
