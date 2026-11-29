package br.com.curso.projeto02;

public class BubbleSort {

    // Ordenação crescente comparando pares adjacentes
    public static void bubbleSortCrescente(int lista[]) {
        int tmp;
        for (int i = 0; i < lista.length; i++) {
            for (int j = 0; j < lista.length - 1; j++) {
                if (lista[j] > lista[j + 1]) {
                    tmp = lista[j];
                    lista[j] = lista[j + 1];
                    lista[j + 1] = tmp;
                }
            }
        }
    }

    // Ordenação decrescente comparando pares adjacentes
    public static void bubbleSortDecrescente(int lista[]) {
        int tmp;
        for (int i = 0; i < lista.length; i++) {
            for (int j = 0; j < lista.length - 1; j++) {
                if (lista[j] < lista[j + 1]) {
                    tmp = lista[j];
                    lista[j] = lista[j + 1];
                    lista[j + 1] = tmp;
                }
            }
        }
    }

}
