# Roteiro de apresentação — Heapsort (30 minutos)

Use este roteiro junto com [apresentacao_heapsort.pptx](./apresentacao_heapsort.pptx). O deck tem 12 slides, com notas do apresentador incorporadas.

| Tempo | Slides | O que dizer |
|---:|---:|---|
| 0:00–2:00 | 1 | Apresente a pergunta: como ordenar muitos itens com pouco espaço? Mostre o heap como árvore lógica dentro de um vetor. |
| 2:00–3:00 | 2 | Explique o percurso: conceito, estrutura, algoritmo, problema e fechamento. |
| 3:00–5:00 | 3 | Posicione o Heapsort: O(n log n) no pior caso e O(1) de memória auxiliar. Comente que ele não é estável. |
| 5:00–8:00 | 4 | Mostre as fórmulas pai(i), esq(i) e dir(i). Peça ao público os filhos do índice 1. |
| 8:00–10:00 | 5 | Defina a propriedade do max-heap e a região do vetor que já fica ordenada após cada extração. |
| 10:00–14:00 | 6 | Explique buildMaxHeap, maxHeapify e o laço principal. Destaque que as folhas já são heaps. |
| 14:00–17:00 | 7 | Faça a execução manual do vetor [4, 10, 3, 5, 1]. Use a barra vertical para separar heap ativo e sufixo ordenado. |
| 17:00–20:00 | 8 | Apresente o ranking de candidatos e os três critérios de ordenação. Relacione desempate a uma ordem total. |
| 20:00–23:00 | 9 | Mostre o fluxo Entrada → Modelo → Heapsort → Saída e explique o comparador. |
| 23:00–25:00 | 10 | Leia duas linhas do exemplo para mostrar o desempate por identificador. |
| 25:00–27:00 | 11 | Retome as garantias: construção linear, ordenação O(n log n), memória O(1), sem estabilidade. |
| 27:00–30:00 | 12 | Abra perguntas. Se necessário, peça ao público para escolher entre Heapsort e Mergesort quando estabilidade for obrigatória. |

## Divisão sugerida entre integrantes

- **Pessoa 1:** slides 1–3, motivação e garantias.
- **Pessoa 2:** slides 4–7, heap e execução manual.
- **Pessoa 3:** slides 8–10, situação-problema, comparador e código.
- **Pessoa 4:** slides 11–12, complexidade, limitações e perguntas.

## Frases-chave para não esquecer

- “O heap é uma árvore completa armazenada no próprio vetor.”
- “No max-heap, o maior elemento sempre está no índice zero.”
- “Depois da troca com o fim, heapify restaura a propriedade no caminho afetado.”
- “O comparador precisa codificar a regra de desempate de forma determinística.”
