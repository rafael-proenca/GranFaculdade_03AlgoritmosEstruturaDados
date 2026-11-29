package br.com.curso.projeto02;

public class SelectionSort {

    // Ordenação crescente buscando o índice do menor elemento a cada iteração
    public static void selectionSortCrescente(int[] lista) {
        int i, j, menor;
        for (i = 0; i < lista.length - 1; i++) {
            menor = i; // assume inicialmente que a posição atual tem o menor valor
            for (j = menor + 1; j < lista.length; j++) {
                if (lista[j] < lista[menor]) {
                    menor = j; // atualiza o índice do menor encontrado
                }
            }
            // Só realiza a troca se encontrou um elemento menor que o atual
            if (menor != i) {
                int tmp = lista[i];
                lista[i] = lista[menor];
                lista[menor] = tmp;
            }
        }
    }

    // Ordenação decrescente buscando o índice do maior elemento a cada iteração
    public static void selectionSortDecrescente(int[] lista) {
        int i, j, maior;
        for (i = 0; i < lista.length - 1; i++) {
            maior = i;
            for (j = maior + 1; j < lista.length; j++) {
                if (lista[j] > lista[maior]) {
                    maior = j;
                }
            }
            if (maior != i) {
                int tmp = lista[i];
                lista[i] = lista[maior];
                lista[maior] = tmp;
            }
        }
    }

}
