package br.com.curso.exemplo01;

public class Principal {

    public static void main(String[] args) {
        // Cria a árvore definindo 37 como nó raiz
        Arvore arvore = new Arvore(37);

        // Insere os demais elementos a partir da raiz
        arvore.inserir(arvore.raiz, 10);
        arvore.inserir(arvore.raiz, 8);
        arvore.inserir(arvore.raiz, 15);
        arvore.inserir(arvore.raiz, 3);
        arvore.inserir(arvore.raiz, 12);
        arvore.inserir(arvore.raiz, 20);

        // Exibe a raiz e compara a saída dos três tipos de percurso
        System.out.println("Raiz: " + arvore.impRaiz());

        System.out.print("Pré-Ordem: ");
        arvore.preOrdem(arvore.raiz);
        System.out.println();

        System.out.print("Ordem Simétrica: ");
        arvore.ordemSimetrica(arvore.raiz);
        System.out.println();

        System.out.print("Pós-Ordem: ");
        arvore.posOrdem(arvore.raiz);
        System.out.println();
    }

}
