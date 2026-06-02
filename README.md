# Comparando as Coleções do Java

Atividade prática para entender as diferenças entre `List`, `Queue`, `Set` e `Map`.

## Parte 1 - List

**Os elementos permaneceram na ordem de inserção?**

Sim.

**Os elementos repetidos foram armazenados?**

Sim.

**Houve diferença visível na saída entre ArrayList e LinkedList?**

Não. As duas exibiram os mesmos elementos na mesma ordem.

**Qual característica principal você observou na interface List?**

Mantém a ordem de inserção e aceita elementos repetidos.

## Parte 2 - Queue

**Qual elemento foi removido primeiro na fila baseada em LinkedList?**

`Bruno`, pois foi o primeiro adicionado.

**Qual elemento foi removido primeiro na PriorityQueue?**

`Ana`, pois a fila seguiu a ordem alfabética.

**As duas filas se comportaram da mesma forma?**

Não. A `LinkedList` seguiu a ordem de chegada. A `PriorityQueue` seguiu a prioridade.

**Qual característica principal você observou na interface Queue?**

Organiza a remoção dos elementos como uma fila. A regra depende da implementação.

## Parte 3 - Set

**Quantos elementos ficaram armazenados em cada Set?**

Quatro elementos.

**O que aconteceu com os nomes repetidos?**

Foram ignorados.

**Qual implementação preservou a ordem de inserção?**

`LinkedHashSet`.

**Qual implementação exibiu os elementos em ordem alfabética?**

`TreeSet`.

**Qual implementação não garantiu ordem?**

`HashSet`.

**Qual característica principal você observou na interface Set?**

Não permite elementos repetidos.

## Parte 4 - Map

**O HashMap manteve a ordem de inserção?**

Não.

**O LinkedHashMap manteve a ordem de inserção?**

Sim.

**Como o TreeMap organizou os elementos?**

Pela ordem crescente das chaves.

**Qual a função da chave em um Map?**

Identificar o valor armazenado. Cada chave deve ser única.

**Qual característica principal você observou na interface Map?**

Armazena dados em pares de chave e valor. As chaves não se repetem, mas os valores podem se repetir.

## Comparação final

| Estrutura | Aceita duplicados | Mantém ordem de inserção | Mantém ordenação |
| --- | --- | --- | --- |
| `ArrayList` | Sim | Sim | Não |
| `LinkedList (List)` | Sim | Sim | Não |
| `LinkedList (Queue)` | Sim | Sim | Não |
| `PriorityQueue` | Sim | Não | Sim, pela prioridade |
| `HashSet` | Não | Não | Não |
| `LinkedHashSet` | Não | Sim | Não |
| `TreeSet` | Não | Não | Sim |
| `HashMap` | Não para chaves | Não | Não |
| `LinkedHashMap` | Não para chaves | Sim | Não |
| `TreeMap` | Não para chaves | Não | Sim, pelas chaves |

## Reflexão final

**Quando você utilizaria uma List?**

Quando preciso manter uma sequência e permitir repetições, como uma lista de compras.

**Quando você utilizaria uma Queue?**

Quando preciso atender itens em uma ordem definida, como uma fila de atendimento.

**Quando você utilizaria um Set?**

Quando não quero itens repetidos, como uma lista de CPFs cadastrados.

**Quando você utilizaria um Map?**

Quando preciso localizar um valor por uma chave, como buscar um cliente pelo CPF.