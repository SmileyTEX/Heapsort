# Situação-problema: premiar os K melhores alunos

## Enunciado (estilo maratona)

A coordenação de um curso precisa premiar os `K` alunos com maiores médias
finais. Como várias pessoas podem ter a mesma nota, o desempate favorece o
aluno mais antigo no curso — ou seja, **maior tempo de casa em anos**.

Dado `N` alunos e `K` vagas de premiação, o programa deve listar os `K`
primeiros colocados em ordem de mérito e, ao final, informar a **nota de
corte** (a menor média entre os premiados).

### Formato de entrada

A primeira linha contém dois inteiros `N` e `K` (`1 <= K <= N <= 10^5`).
Cada uma das `N` linhas seguintes tem:

```
matricula nome media tempoCasa
```

### Formato de saída

```
SELECIONADOS
i) matricula nome media tempoCasa anos
...
NOTA_DE_CORTE media
```

## Por que Heapsort resolve bem?

Quando `K` é muito menor que `N`, ordenar tudo custa `O(N log N)` e aloca a
lista inteira. Usando um **heap binário máximo** com um comparador de mérito
(média decrescente, tempo de casa crescente), conseguimos:

1. construir o heap em `O(N)` (fase *buildHeap*);
2. extrair o máximo `K` vezes, cada extração custa `O(log N)`;
3. total: `O(N + K log N)` — e a variante que mantém apenas uma heap de
   tamanho `K` trabalha em `O(N log K)` com memória `O(K)`.

O heap atua como fila de prioridade natural: o elemento de maior mérito fica
sempre na raiz, e a operação `siftDown` restaura a propriedade de heap em
percurso de descida, sem precisar ordenar o restante da lista.

## Solução em Java

O código está dividido em três classes:

- `HeapSort.java` — heapsort genérico in-place com `Comparator`.
- `Aluno.java` — modelo do aluno e comparador de mérito composto.
- `Main.java` — leitura da entrada, ordenação parcial e formatação.

Fluxo da solução:

1. ler `N`, `K` e a lista de alunos;
2. aplicar `HeapSort.sort(alunos, Aluno.MERITO)`;
3. imprimir os `K` primeiros e a nota de corte (`alunos[K-1].media`).

### Teste rápido

Com `examples/entrada-ranking.txt` (8 alunos, 3 vagas), a saída é:

```
SELECIONADOS
1) 450 Fabio 95.00 3 anos
2) 150 Carla 95.00 3 anos
3) 205 Bruno 95.00 1 anos
NOTA_DE_CORTE 95.00
```

Note que Carla e Fabio empacam com Bruno em nota 95, mas Carla e Fabio têm
3 anos de casa contra 1 de Bruno — logo, o critério "mais antigo primeiro" coloca Bruno depois. Casos como esse provam que o comparador
composto está funcionando.

