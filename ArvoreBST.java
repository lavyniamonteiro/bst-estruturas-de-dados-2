// =====================================================================
//  Árvore Binária de Busca (BST)
//  Trabalho de Estruturas de Dados 2 - Unipê - Prof. Ed
//  Dupla: Lavynia e Taty
//
//  Como rodar (na pasta do repositório):
//      javac -encoding UTF-8 -d out src/ArvoreBST.java
//      java -cp out ArvoreBST
//
//  Regra da BST: em qualquer nó, tudo que está à ESQUERDA é menor
//  e tudo que está à DIREITA é maior.
// =====================================================================
public class ArvoreBST {

    // ---------------------------------------------------------------
    // 1. O NÓ: guarda uma chave e duas referências (esquerda e direita).
    //    Quando não existe filho, a referência fica null.
    // ---------------------------------------------------------------
    static class No {
        int chave;
        No esquerda;
        No direita;

        No(int chave) {
            this.chave = chave;
            this.esquerda = null;
            this.direita = null;
        }
    }

    // A árvore só precisa saber onde está a raiz.
    private No raiz;

    // ---------------------------------------------------------------
    // 2. INSERÇÃO (recursiva)
    //    Desce pelo jogo do "maior ou menor" até achar um lugar vazio.
    // ---------------------------------------------------------------
    public void inserir(int chave) {
        raiz = inserir(raiz, chave);
    }

    private No inserir(No atual, int chave) {
        // Achou um lugar vazio: o novo nó entra aqui, como folha.
        if (atual == null) {
            return new No(chave);
        }

        if (chave < atual.chave) {
            // Menor: continua pela esquerda.
            atual.esquerda = inserir(atual.esquerda, chave);
        } else if (chave > atual.chave) {
            // Maior: continua pela direita.
            atual.direita = inserir(atual.direita, chave);
        }
        // Se for igual, a chave já existe: não faz nada (sem repetidos).

        // Devolve o nó para o pai religar a referência.
        return atual;
    }

    // ---------------------------------------------------------------
    // 3. BUSCA
    //    Mesmo caminho da inserção, mas só responde se achou ou não.
    // ---------------------------------------------------------------
    public boolean buscar(int chave) {
        No atual = raiz;

        while (atual != null) {
            if (chave == atual.chave) {
                return true;                  // achou!
            } else if (chave < atual.chave) {
                atual = atual.esquerda;       // menor: vai pra esquerda
            } else {
                atual = atual.direita;        // maior: vai pra direita
            }
        }

        return false;                         // chegou no null: não existe
    }

    // ---------------------------------------------------------------
    // 4. REMOÇÃO
    //    Primeiro busca o nó; depois depende de quantos filhos ele tem.
    // ---------------------------------------------------------------
    public void remover(int chave) {
        raiz = remover(raiz, chave);
    }

    private No remover(No atual, int chave) {
        // A chave não está na árvore.
        if (atual == null) {
            return null;
        }

        // Ainda procurando o nó: mesmo jogo do "maior ou menor".
        if (chave < atual.chave) {
            atual.esquerda = remover(atual.esquerda, chave);
            return atual;
        }
        if (chave > atual.chave) {
            atual.direita = remover(atual.direita, chave);
            return atual;
        }

        // Achou o nó que vai ser removido.

        // Caso 1: é uma folha (sem filhos). O pai passa a apontar para null.
        if (atual.esquerda == null && atual.direita == null) {
            return null;
        }

        // Caso 2: tem um filho só. Esse filho sobe e ocupa o lugar.
        if (atual.esquerda == null) {
            return atual.direita;
        }
        if (atual.direita == null) {
            return atual.esquerda;
        }

        // Caso 3: tem dois filhos.
        // Passo 1: acha o sucessor (o menor da subárvore direita)
        //          e copia a chave dele para este nó.
        No sucessor = menor(atual.direita);
        atual.chave = sucessor.chave;

        // Passo 2: remove o sucessor lá de baixo (ele cai no caso 1 ou 2).
        atual.direita = remover(atual.direita, sucessor.chave);
        return atual;
    }

    // Menor nó de uma subárvore: vai sempre para a esquerda.
    private No menor(No atual) {
        while (atual.esquerda != null) {
            atual = atual.esquerda;
        }
        return atual;
    }

    // ---------------------------------------------------------------
    // 5. PERCURSOS
    //    Os três são iguais. Só muda QUANDO o nó é impresso.
    // ---------------------------------------------------------------

    // Pré-ordem: nó, esquerda, direita
    public void preOrdem(No no) {
        if (no == null) return;
        System.out.print(no.chave + " ");   // <-- ANTES
        preOrdem(no.esquerda);
        preOrdem(no.direita);
    }

    // Em-ordem: esquerda, nó, direita  (sai em ordem crescente!)
    public void emOrdem(No no) {
        if (no == null) return;
        emOrdem(no.esquerda);
        System.out.print(no.chave + " ");   // <-- NO MEIO
        emOrdem(no.direita);
    }

    // Pós-ordem: esquerda, direita, nó
    public void posOrdem(No no) {
        if (no == null) return;
        posOrdem(no.esquerda);
        posOrdem(no.direita);
        System.out.print(no.chave + " ");   // <-- DEPOIS
    }

    // ---------------------------------------------------------------
    // 6. ALTURA: quantos níveis tem o caminho mais longo.
    // ---------------------------------------------------------------
    public int altura(No no) {
        if (no == null) return 0;
        int alturaEsquerda = altura(no.esquerda);
        int alturaDireita = altura(no.direita);
        return 1 + Math.max(alturaEsquerda, alturaDireita);
    }

    // ---------------------------------------------------------------
    // Funções de apoio para imprimir na tela
    // ---------------------------------------------------------------
    public void imprimirPercursos() {
        System.out.print("Pré-ordem: "); preOrdem(raiz); System.out.println();
        System.out.print("Em-ordem:  "); emOrdem(raiz);  System.out.println();
        System.out.print("Pós-ordem: "); posOrdem(raiz); System.out.println();
    }

    public void mostrarEmOrdem(String titulo) {
        System.out.print(titulo + " -> em-ordem: ");
        emOrdem(raiz);
        System.out.println();
    }

    // ---------------------------------------------------------------
    // TESTES
    // ---------------------------------------------------------------
    public static void main(String[] args) {
        ArvoreBST arvore = new ArvoreBST();

        // Teste 1: montar a árvore do vídeo
        int[] chaves = {50, 30, 70, 20, 40, 60, 80};
        for (int c : chaves) {
            arvore.inserir(c);
        }
        System.out.println("== Árvore montada com 50, 30, 70, 20, 40, 60, 80 ==");
        arvore.imprimirPercursos();
        System.out.println("Altura: " + arvore.altura(arvore.raiz) + " (7 nós em só 3 níveis)");

        // Teste 2: chave repetida é ignorada
        arvore.inserir(30);
        arvore.mostrarEmOrdem("\nInserindo o 30 de novo");

        // Teste 3: busca
        System.out.println("\nBuscar 60: " + (arvore.buscar(60) ? "encontrado" : "não encontrado"));
        System.out.println("Buscar 65: " + (arvore.buscar(65) ? "encontrado" : "não encontrado"));

        // Teste 4: os três casos de remoção
        System.out.println();
        arvore.remover(20);
        arvore.mostrarEmOrdem("Remove 20 (caso 1: folha)      ");
        arvore.remover(30);
        arvore.mostrarEmOrdem("Remove 30 (caso 2: um filho)   ");
        arvore.remover(50);
        arvore.mostrarEmOrdem("Remove 50 (caso 3: dois filhos)");
        System.out.println("Nova raiz: " + arvore.raiz.chave);

        // Teste 5: inserindo em ordem, a árvore degenera
        ArvoreBST torta = new ArvoreBST();
        int[] ordenadas = {10, 20, 30, 40, 50};
        for (int c : ordenadas) {
            torta.inserir(c);
        }
        System.out.println("\n== Inserindo em ordem: 10, 20, 30, 40, 50 ==");
        System.out.println("Altura da árvore: " + torta.altura(torta.raiz) + " (virou uma lista!)");
    }
}
