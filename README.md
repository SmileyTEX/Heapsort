# Seminário EDL — Heapsort

**Grupo:** *(preencher com os nomes dos integrantes)*

**Tema:** Método de ordenação Heapsort, com aplicação prática em seleção
por prioridade (fila de prioridade com heap binário).

Este repositório reúne os três artefatos exigidos pelo seminário:

| Artefato | Local |
|---|---|
| Guia de estudo | [guia/GUIA_HEAPSORT.md](guia/GUIA_HEAPSORT.md) |
| Situação-problema e solução | [docs/SITUACAO_PROBLEMA.md](docs/SITUACAO_PROBLEMA.md) |
| Código-fonte (Java) | [src/main/java/br/edu/heapsort](src/main/java/br/edu/heapsort) |
| Casos de teste | [src/test/java/br/edu/heapsort](src/test/java/br/edu/heapsort) |
| Exemplos de entrada/saída | [examples](examples) |
| Apresentação (slides) | [apresentacao/heapsort-apresentacao.pptx](apresentacao/heapsort-apresentacao.pptx) |

## Como compilar e executar

Pré-requisito: JDK 17 ou superior.

```bash
# Linux/macOS
javac -d out $(find src/main/java -name '*.java')
java -cp out br.edu.heapsort.Main examples/entrada-ranking.txt

# Windows (PowerShell)
javac -d out (Get-ChildItem -Recurse src\main\java\*.java).FullName
java -cp out br.edu.heapsort.Main examples/entrada-ranking.txt
```

Saída esperada:

```
SELECIONADOS
1) 450 Fabio 95.00 3 anos
2) 150 Carla 95.00 3 anos
3) 205 Bruno 95.00 1 anos
NOTA_DE_CORTE 95.00
```

## Referências

- CORMEN, T. H. et al. *Introduction to Algorithms*. 3. ed. MIT Press, 2009. Capítulo 6 — Heapsort.
- SEDGEWICK, R.; WAYNE, K. *Algorithms*. 4. ed. Addison-Wesley, 2011. Seção 2.4 — Priority Queues.
- WEISS, M. A. *Data Structures and Algorithm Analysis in Java*. 3. ed. Pearson, 2012.
