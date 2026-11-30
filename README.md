# Árvore Binária de Busca (BST) em Java

Trabalho em vídeo de **Estruturas de Dados 2**, **Unipê**, com o **Prof. Ed**.
Tema escolhido: **Árvore Binária de Busca (BST)**.

![Cenas do vídeo: busca, remoção, percursos e código](<img width="1200" height="344" alt="image" src="https://github.com/user-attachments/assets/7ee9dac7-2dba-4578-8a30-eb989b9fd3d9" />
)

## 🎬 Vídeo

**Assista aqui:** [LINK_DO_VIDEO](https://youtu.be/Wi2aKZvnwOM?is=A0w921qhQIL15TtW)

O vídeo é vertical, tem cerca de 14 minutos e é dividido em 7 cenas:

| Cena | Conteúdo |
|---|---|
| 1 | O problema: procurar em um milhão de contatos fora de ordem |
| 2 | O que é uma BST e a regra "menores à esquerda, maiores à direita" |
| 3 | Busca e inserção, passo a passo |
| 4 | Remoção e os seus três casos (folha, um filho, dois filhos) |
| 5 | Percursos: pré-ordem, em-ordem e pós-ordem |
| 6 | O código em Java explicado bloco por bloco, com a execução no terminal |
| 7 | Complexidade: O(h), O(log n) no caso balanceado e O(n) no pior caso |

## 👩‍💻 Dupla

- **Lavynia Monteiro Rodrigues**
- **Tatyanne Vitoria Bianor Guedes**

## 📚 O que é uma BST

Uma Árvore Binária de Busca é uma árvore em que cada nó tem no máximo dois filhos e segue uma regra:

> Em qualquer nó, todas as chaves da **subárvore esquerda são menores** e todas as da **subárvore direita são maiores**.

Por causa dessa regra, buscar uma chave funciona como o jogo do "maior ou menor". A cada comparação descartamos um lado inteiro da árvore.

### Operações implementadas

| Operação | Como funciona | Custo |
|---|---|---|
| `inserir` | Desce comparando até achar uma referência `null` e cria o nó ali, como folha. Chave repetida é ignorada. | O(h) |
| `buscar` | Desce comparando. Para quando acha a chave ou chega em `null`. | O(h) |
| `remover` | **Caso 1:** o nó é uma folha e simplesmente sai. **Caso 2:** o nó tem um filho, que sobe no lugar dele. **Caso 3:** o nó tem dois filhos e é trocado pelo sucessor (o menor da subárvore direita). | O(h) |
| `preOrdem` | nó → esquerda → direita | O(n) |
| `emOrdem` | esquerda → nó → direita (sempre sai **em ordem crescente**) | O(n) |
| `posOrdem` | esquerda → direita → nó | O(n) |
| `altura` | Número de níveis da árvore | O(n) |

### Complexidade

`h` é a altura da árvore:

- **Árvore balanceada:** h ≈ log₂ n. Com 1 milhão de chaves, são umas **20 comparações**. O custo é **O(log n)**.
- **Pior caso:** quando as chaves chegam já ordenadas (10, 20, 30, 40, 50), a árvore vira uma "escadinha" e h = n. O custo cai para **O(n)**, igual a uma lista. Árvores autobalanceadas, como a **AVL** e a **rubro-negra**, resolvem isso com rotações.

## 📁 Estrutura do repositório

```
bst-estruturas-de-dados-2/
├── README.md               ← este arquivo
├── src/
│   └── ArvoreBST.java      ← código completo e comentado (nó, inserção, busca, remoção, percursos e testes)
└── docs/
    ├── saida-esperada.txt  ← o que o programa imprime no terminal
    └── preview.png         ← cenas do vídeo
```

## ▶️ Como compilar e executar

### Pré-requisito

É preciso ter o **JDK 8 ou mais novo**. Para conferir, rode no terminal:

```bash
java -version
javac -version
```

Se o comando não for encontrado, instale o JDK (por exemplo, o [Eclipse Temurin](https://adoptium.net/)).

### Passo a passo

1. Baixe o repositório. Pode ser pelo botão verde **Code → Download ZIP** ou com:
   ```bash
   git clone LINK_DO_REPOSITORIO
   cd bst-estruturas-de-dados-2
   ```
2. Compile:
   ```bash
   javac -encoding UTF-8 -d out src/ArvoreBST.java
   ```
3. Execute:
   ```bash
   java -cp out ArvoreBST
   ```

> **Windows:** se os acentos aparecerem estranhos no terminal, rode `chcp 65001` antes do passo 3.

### Saída esperada

```
== Árvore montada com 50, 30, 70, 20, 40, 60, 80 ==
Pré-ordem: 50 30 20 40 70 60 80
Em-ordem:  20 30 40 50 60 70 80
Pós-ordem: 20 40 30 60 80 70 50
Altura: 3 (7 nós em só 3 níveis)

Inserindo o 30 de novo -> em-ordem: 20 30 40 50 60 70 80

Buscar 60: encontrado
Buscar 65: não encontrado

Remove 20 (caso 1: folha)       -> em-ordem: 30 40 50 60 70 80
Remove 30 (caso 2: um filho)    -> em-ordem: 40 50 60 70 80
Remove 50 (caso 3: dois filhos) -> em-ordem: 40 60 70 80
Nova raiz: 60

== Inserindo em ordem: 10, 20, 30, 40, 50 ==
Altura da árvore: 5 (virou uma lista!)
```

### O que cada teste mostra

1. **Montagem da árvore do vídeo:** os três percursos e a altura. A em-ordem sai ordenada.
2. **Chave repetida:** inserir o 30 de novo não muda nada.
3. **Busca:** uma chave que existe (60) e uma que não existe (65).
4. **Remoção:** um exemplo de cada caso (20 é folha, 30 tem um filho, 50 tem dois filhos e é trocado pelo sucessor 60).
5. **Pior caso:** inserindo 10, 20, 30, 40, 50 em ordem, a altura fica 5 e a árvore vira uma lista.

## 🔗 Referências

- Material e aulas do Prof. Ed, Estruturas de Dados 2, Unipê.
- [Visualizador de Estruturas de Dados](https://github.com/ed1rac/Visualizador-de-Estruturas-de-Dados), do Prof. Ed.
- CORMEN, T. H. et al. *Algoritmos: Teoria e Prática*. Capítulo 12: Árvores de Busca Binária.
