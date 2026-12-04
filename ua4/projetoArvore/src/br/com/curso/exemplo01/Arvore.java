package br.com.curso.exemplo01;

public class Arvore {

   // Nó raiz: ponto de partida de todas as operações na árvore
    No raiz;

    // Construtor: cria a árvore definindo o primeiro valor como raiz
    public Arvore(int valor) {
        this.raiz = new No(valor);
    }

    // Retorna o valor armazenado no nó raiz
    public int impRaiz() {
        return raiz.valor;
    }

    // Inserção recursiva: busca um espaço vazio respeitando a regra da ABB
    public void inserir(No r, int valor) {
        // Se o valor for menor que o nó atual, tenta inserir na subárvore esquerda
        if (valor < r.valor) {
            if (r.esq != null) {
                // Esquerda ocupada: desce recursivamente para a subárvore esquerda
                inserir(r.esq, valor);
            } else {
                // Espaço vazio encontrado: cria o novo nó à esquerda
                r.esq = new No(valor);
            }
        // Caso o valor seja maior ou igual ao nó atual, tenta inserir na direita
        } else {
            if (r.dir != null) {
                // Direita ocupada: desce recursivamente para a subárvore direita
                inserir(r.dir, valor);
            } else {
                // Espaço vazio encontrado: cria o novo nó à direita
                r.dir = new No(valor);
            }
        }
    }

    // Percurso em Pré-Ordem: Raiz -> Esquerda -> Direita
    public void preOrdem(No r) {
        if (r != null) {
            System.out.print(r.valor + " "); // 1. Visita a raiz
            preOrdem(r.esq);                 // 2. Percorre a esquerda
            preOrdem(r.dir);                 // 3. Percorre a direita
        }
    }

    // Percurso em Ordem Simétrica: Esquerda -> Raiz -> Direita
    public void ordemSimetrica(No r) {
        if (r != null) {
            ordemSimetrica(r.esq);           // 1. Percorre a esquerda
            System.out.print(r.valor + " "); // 2. Visita a raiz
            ordemSimetrica(r.dir);           // 3. Percorre a direita
        }
    }

    // Percurso em Pós-Ordem: Esquerda -> Direita -> Raiz
    public void posOrdem(No r) {
        if (r != null) {
            posOrdem(r.esq);                 // 1. Percorre a esquerda
            posOrdem(r.dir);                 // 2. Percorre a direita
            System.out.print(r.valor + " "); // 3. Visita a raiz
        }
    }

}
