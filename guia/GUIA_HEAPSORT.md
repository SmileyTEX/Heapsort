# Guia de Estudo — Heapsort

## 1. O que é o Heapsort?

Heapsort é um método de ordenação **por seleção** baseado em uma estrutura de dados chamada **heap binário**. Ele funciona em duas fases:

1. **buildHeap** — transforma o vetor em um max-heap (pai sempre maior ou igual aos filhos);
2. **extração repetida** — troca a raiz (maior elemento) com a última posição, reduz o tamanho do heap e restaura a propriedade com **siftDown**.

É um algoritmo **in-place** (memória extra O(1)), **não estável** e com pior caso **O(n log n)** — sem o comportamento quadrático de Quicksort e sem a memória extra do Mergesort.

## 2. O heap binário

O heap é um array que representa uma árvore binária completa:

| Posição i | Significado |
|---|---|
| 0 | raiz (máximo no max-heap) |
| 2i + 1 | filho à esquerda |
| 2i + 2 | filho à direita |
| (i - 1) / 2 | pai |

Propriedade de max-heap: `a[pai] >= a[filho]` para todo nó. Isso garante que o maior elemento está sempre na posição 0.

**Visualização** — vetor `[50, 30, 40, 10, 20, 35]` como árvore:

```
        50
       /  \
     30    40
    / \   /
  10  20 35
```

## 3. As operações fundamentais

### siftDown (desce)

Compara o nó com os filhos, troca com o **maior filho** se necessário e repete até a propriedade valer. Custo: **O(log n)** (altura da árvore).

### buildHeap (construção de baixo para cima)

Aplica `siftDown` a partir do último pai (`n/2 - 1`) até a raiz. Custo total: **O(n)** — a maioria dos nós está perto das folhas e desce pouco, então a soma das alturas ponderadas é linear.

### sort (ordenação)

```
buildHeap(a)                    // O(n)
para end = n-1 até 1:
    troca a[0] com a[end]       // maior vai para o fim
    siftDown(a, 0, end)         // O(log n)
```

Total: **O(n log n)** no pior, médio e melhor caso (assimptoticamente).

## 4. Comparação com outros métodos

| Algoritmo | Pior caso | Memória extra | Estável? |
|---|---|---|---|
| Quicksort | O(n²) | O(log n) | Não |
| Mergesort | O(n log n) | O(n) | Sim |
| Heapsort | **O(n log n)** | **O(1)** | Não |

## 5. Heapsort como fila de prioridade

O heap é a estrutura por trás da **fila de prioridade**: inserção e consulta do máximo/mínimo em O(log n). No nosso seminário, ele resolve a situação-problema de **selecionar os K melhores alunos** por mérito (ver [SITUACAO_PROBLEMA.md](../docs/SITUACAO_PROBLEMA.md)):

- com heapsort completo sobre N alunos: `O(N + K log N)` após o buildHeap, porque basta extrair K vezes;
- com um heap de tamanho K: `O(N log K)` e memória `O(K)`.

O comparador de mérito usa **média decrescente** e, em empate, **tempo de casa decrescente** (aluno mais antigo primeiro).

## 6. O código do projeto

- [`HeapSort.java`](../src/main/java/br/edu/heapsort/HeapSort.java) — heapsort genérico in-place com `Comparator`: `buildHeap` + laço de extração + `siftDown`.
- [`Aluno.java`](../src/main/java/br/edu/heapsort/Aluno.java) — modelo com o comparador composto `MERITO`.
- [`Main.java`](../src/main/java/br/edu/heapsort/Main.java) — leitura da entrada, ordenação e impressão dos K primeiros com a nota de corte.

## 7. Exercícios de fixação

1. Mostre o estado do array `[4, 10, 3, 5, 1]` depois do buildHeap. *(Resposta: `[10, 5, 3, 4, 1]`.)*
2. Por que buildHeap é O(n) e não O(n log n)? *(A maioria dos nós está perto das folhas e desce pouco; a soma das alturas ponderada é linear.)*
3. Ordenar `[10, 5, 3, 4, 1]` com heapsort: liste o array após cada extração. *(Após cada troca+siftDown: `[5,4,3,1,10]`, `[4,1,3,5,10]`, `[3,1,4,5,10]`, `[1,3,4,5,10]` — ordenado.)*
4. Heapsort é estável? Justifique com um contraexemplo. *(Não: a troca raiz-fim pode reordenar elementos iguais.)*
5. No problema dos K melhores alunos, quando vale a pena usar o heap de tamanho K em vez de ordenar tudo? *(Quando K << N: o custo cai de O(N log N) para O(N log K) e a memória de O(N) para O(K).)*

## 8. Roteiro de estudo sugerido (1 semana)

- **Dia 1:** árvore binária completa e representação em array; desenhar heaps.
- **Dia 2:** siftDown e buildHeap na mão, com vetores pequenos.
- **Dia 3:** heapsort completo passo a passo; comparar com Quicksort/Mergesort.
- **Dia 4:** fila de prioridade e a situação-problema do ranking.
- **Dia 5:** ler o código do projeto e rodar `examples/entrada-ranking.txt`.
- **Dia 6:** resolver os exercícios sem consultar as respostas.
- **Dia 7:** revisar com os slides em `apresentacao/`.

## 9. Referências

- CORMEN, T. H. et al. *Introduction to Algorithms*. 3. ed. MIT Press, 2009. Capítulo 6 — Heapsort.
- SEDGEWICK, R.; WAYNE, K. *Algorithms*. 4. ed. Addison-Wesley, 2011. Seção 2.4 — Priority Queues.
- WEISS, M. A. *Data Structures and Algorithm Analysis in Java*. 3. ed. Pearson, 2012.

