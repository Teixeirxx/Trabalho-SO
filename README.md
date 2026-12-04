# Trabalho Prático de Sistemas Operativos 2026/2027

Sistema de processamento concorrente de tarefas (produtor-consumidor) em Java, com fila partilhada de capacidade limitada implementada com semáforos.

## Requisitos

- JDK 17 ou superior (`javac` e `java` disponíveis no PATH)

Para confirmar a versão instalada:

```
java -version
```

## Estrutura

```
src/main/java/pt/ipp/estg/pp/trabalhoso/
├── Main.java          Configuração, arranque e terminação do sistema
├── Task.java          Tarefa (identificador e valor)
├── TaskQueue.java     Fila partilhada de capacidade limitada (buffer circular + semáforos)
├── Producer.java      Thread produtora
├── Consumer.java      Thread consumidora
└── SystemStats.java   Estatísticas (tarefas produzidas e processadas)
```

## Compilação

Na pasta raiz do projeto (a que contém `src`):

```
javac -d out src/main/java/pt/ipp/estg/pp/trabalhoso/*.java
```

Os ficheiros `.class` ficam na pasta `out`.

## Execução

```
java -cp out pt.ipp.estg.pp.trabalhoso.Main <produtores> <consumidores> <tarefas> <capacidade> <sincronizacao>
```

| Argumento | Descrição |
|---|---|
| `produtores` | Número de threads produtoras |
| `consumidores` | Número de threads consumidoras |
| `tarefas` | Número total de tarefas a produzir |
| `capacidade` | Capacidade máxima da fila partilhada |
| `sincronizacao` | `true` para proteger o contador partilhado; `false` para demonstrar a race condition |

Os cinco argumentos são obrigatórios. O argumento `sincronizacao` só é ativado com `true`; qualquer outro valor é interpretado como `false`.

### Cenários das experiências

Número de tarefas e capacidade da fila constantes em todos os cenários:

```
java -cp out pt.ipp.estg.pp.trabalhoso.Main 1 1 100 10 true
java -cp out pt.ipp.estg.pp.trabalhoso.Main 2 1 100 10 true
java -cp out pt.ipp.estg.pp.trabalhoso.Main 1 2 100 10 true
java -cp out pt.ipp.estg.pp.trabalhoso.Main 2 2 100 10 true
```

### Demonstração da race condition

Sem sincronização, o contador de tarefas processadas fica abaixo do total:

```
java -cp out pt.ipp.estg.pp.trabalhoso.Main 2 2 1000 10 false
```

Com sincronização, o contador coincide sempre com o total:

```
java -cp out pt.ipp.estg.pp.trabalhoso.Main 2 2 1000 10 true
```
### Porquê uma espera de 5 ms no processamento

Na primeira versão, o processamento de cada tarefa era apenas o cálculo do quadrado do valor,
uma operação que demora nanossegundos. Nessas condições, os quatro cenários apresentaram
tempos praticamente iguais (cerca de 21 ms), porque o tempo total era dominado pela criação
das threads e pela escrita no ecrã, e não pelo processamento das tarefas. Assim, não era
possível observar o impacto do número de produtores e consumidores no desempenho.

Para simular tarefas com um custo de processamento real, foi acrescentada uma espera de
5 ms (Thread.sleep(5)) por tarefa no consumidor. Com esta alteração, as diferenças entre
cenários tornaram-se visíveis: com um consumidor, o tempo total ronda os 640 ms; com dois
consumidores, desce para cerca de 320 ms.


## Output

Durante a execução, cada consumidor mostra as tarefas que processa (valor e quadrado).
No fim da execução são apresentados:

- número de tarefas produzidas;
- número de tarefas processadas;
- número de tarefas processadas por cada consumidor;
- tempo total de execução, em milissegundos.

## Execução no IntelliJ

1. Abrir `Main.java`.
2. Run → Edit Configurations → Program arguments, por exemplo: `2 2 100 10 true`.
3. Executar a configuração.