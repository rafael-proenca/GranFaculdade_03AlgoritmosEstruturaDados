package br.com.curso.projeto02;

public class InsertionSort {

    // Ordenação crescente elegendo uma chave e deslocando maiores para a direita
    public static void insertionSortCrescente(int[] lista) {
        int i, j, chave;
        // Começa do índice 1 (segundo elemento)
        for (i = 1; i < lista.length; i++) {
            chave = lista[i];
            // Desloca à direita enquanto houver elementos maiores que a chave
            for (j = i - 1; (j >= 0) && (lista[j] > chave); j--) {
                lista[j + 1] = lista[j];
            }
            // Encaixa a chave na posição correta
            lista[j + 1] = chave;
        }
    }

    // Ordenação decrescente deslocando elementos menores para a direita
    public static void insertionSortDecrescente(int[] lista) {
        int i, j, chave;
        for (i = 1; i < lista.length; i++) {
            chave = lista[i];
            for (j = i - 1; (j >= 0) && (lista[j] < chave); j--) {
                lista[j + 1] = lista[j];
            }
            lista[j + 1] = chave;
        }
    }

}
