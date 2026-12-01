package br.edu.heapsort;

import java.util.Comparator;
import java.util.List;

/**
 * Heapsort genérico in-place usando max-heap binário representado em array.
 *
 * Complexidade:
 *  - buildHeap: O(n)
 *  - cada extração (troca + siftDown): O(log n)
 *  - total: O(n log n) no pior caso, com O(1) de memória extra.
 */
public final class HeapSort {

    private HeapSort() { }

    /** Ordena a lista in-place em ordem crescente segundo o comparador. */
    public static <T> void sort(List<T> list, Comparator<T> cmp) {
        int n = list.size();
        buildHeap(list, n, cmp);
        for (int end = n - 1; end > 0; end--) {
            swap(list, 0, end);          // raiz (maior) vai para o fim
            siftDown(list, 0, end, cmp); // restaura heap em [0, end)
        }
    }

    /** Fase 1: transforma o array em max-heap, de baixo para cima. */
    private static <T> void buildHeap(List<T> a, int n, Comparator<T> cmp) {
        for (int i = n / 2 - 1; i >= 0; i--) {
            siftDown(a, i, n, cmp);
        }
    }

    /** Fase 2: desce o elemento até respeitar a propriedade de max-heap. */
    private static <T> void siftDown(List<T> a, int i, int n, Comparator<T> cmp) {
        while (true) {
            int left = 2 * i + 1;
            int right = 2 * i + 2;
            int maior = i;
            if (left < n && cmp.compare(a.get(left), a.get(maior)) > 0) maior = left;
            if (right < n && cmp.compare(a.get(right), a.get(maior)) > 0) maior = right;
            if (maior == i) return;
            swap(a, i, maior);
            i = maior;
        }
    }

    private static <T> void swap(List<T> a, int i, int j) {
        T tmp = a.get(i);
        a.set(i, a.get(j));
        a.set(j, tmp);
    }
}
