# Lista Duplamente Encadeada em Java

Lista Duplamente Encadeada em Java, utilizando nós que armazenam referências para o próximo e o anterior elemento da lista.

## Como Funciona a Lista Duplamente Encadeada

Diferente de uma **lista simplesmente encadeada** (https://github.com/rose-del/lista-encadeada-java), a lista duplamente encadeada permite navegar:

➡️ Para frente
⬅️ Para trás

Cada nodo possui duas referências:

```
NULL ← [5] ⇄ [15] ⇄ [10] ⇄ [20] ⇄ [30] ⇄ [40] ⇄ [50] → NULL
```

Isso permite:

* Remoções mais eficientes
* Navegação bidirecional
* Inserções flexíveis

## Estrutura

O projeto é composto por **3 classes principais**:

### `Nodo`

Representa cada elemento da lista.

Cada nodo contém:

* `valor` → valor armazenado
* `proximo` → referência para o próximo nodo
* `anterior` → referência para o nodo anterior

### `ListaDuplamenteEncadeada`

Classe responsável por gerenciar a lista.

#### Atributos:

* `primeiro` → referência para o primeiro nodo
* `tamanho` → quantidade de elementos

#### Métodos Implementados:

| Método                         | Descrição                             |
| ------------------------------ | ------------------------------------- |
| `size()`                       | Retorna o tamanho da lista            |
| `addElemento(int elemento)`    | Adiciona elemento no final            |
| `get(int index)`               | Retorna o nodo em uma posição         |
| `add(int index, int elemento)` | Insere elemento em posição específica |
| `remove(int index)`            | Remove elemento em uma posição        |


### `Main`

Classe responsável por testar e demonstrar o funcionamento da lista.

Ela executa:

* Inserções no final
* Inserções em posições específicas
* Impressão da lista para frente
* Impressão da lista para trás
* Remoção de elementos

## Exemplo de Execução

Saída esperada ao executar o programa:

```
Tamanho: 4

Tamanho após adds: 7

--- Para frente ---
Posição 0: 5
Posição 1: 15
Posição 2: 10
Posição 3: 20
Posição 4: 30
Posição 5: 40
Posição 6: 50

--- Para trás ---
50
40
30
20
10
15
5

Tamanho após removes: 5
```

## Como Executar

### 1. Clone o repositório

```bash
git clone https://github.com/rose-del/lista-duplamente-encadeada-java.git
```

### 2. Compile os arquivos

```bash
javac *.java
```

### 3. Execute o programa

```bash
java Main
```
