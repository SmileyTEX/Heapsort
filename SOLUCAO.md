# Solução Java — Ranking de bolsas com Heapsort

## Problema
Uma universidade recebe `N` candidatos a uma bolsa e seleciona os `K` primeiros. Cada candidato possui `id`, `nome`, `nota` (0 a 100) e `experiencia` em anos. O ranking usa três critérios, nesta ordem: maior nota; em empate, maior experiência; persistindo empate, menor ID.

A saída exibe os selecionados e a nota de corte (nota do candidato na posição K). O formato é pensado para exercícios estilo maratona: uma linha de entrada, processamento determinístico e saída verificável.

## Heapsort aplicado
`RankingCandidatos.heapsort` constrói um heap e faz as remoções in-place. A comparação foi escrita para que os piores candidatos sejam removidos primeiro; ao final, o vetor fica melhor → pior. Complexidade: `O(N log N)` tempo no pior caso e `O(1)` memória auxiliar (desconsiderando a entrada). Heapsort é adequado quando precisamos de limite de memória e tempo previsível.

## Como executar
Requer JDK 17+ (records).

```powershell
& "C:\Program Files\Java\jdk-21.0.12\bin\javac.exe" -d target/classes src/main/java/br/edu/heapsort/RankingCandidatos.java
Get-Content examples/entrada-ranking.txt | & "C:\Program Files\Java\jdk-21.0.12\bin\java.exe" -cp target/classes br.edu.heapsort.RankingCandidatos
```

Também é possível usar `javac`/`java` no `PATH`.

## Formato
Entrada: `N K`, seguida de `N` linhas `id nome nota experiencia`. Nomes não possuem espaços. Linhas vazias e comentários iniciados por `#` são ignorados.

Saída: `K` linhas ordenadas e a linha `NOTA_DE_CORTE`. Para `K=0`, a nota de corte é inexistente.

## Exemplo
Arquivos em [`examples/`](../examples/): `entrada-ranking.txt` e `saida-ranking.txt`.

## Teste rápido

```powershell
& "C:\Program Files\Java\jdk-21.0.12\bin\javac.exe" -d target/classes src/main/java/br/edu/heapsort/RankingCandidatos.java
$result = Get-Content examples/entrada-ranking.txt | & "C:\Program Files\Java\jdk-21.0.12\bin\java.exe" -cp target/classes br.edu.heapsort.RankingCandidatos
$result | Should -Contain '1) 150 Carla 95.00 3 anos'
$result | Should -Contain 'NOTA_DE_CORTE 95.00'
```
