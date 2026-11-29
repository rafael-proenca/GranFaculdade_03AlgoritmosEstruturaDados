package br.com.curso.projeto02;

public class Ordenacao {

    public static void main(String[] args) {
        int[] lista = new int[3];
        lista[0] = 9;
        lista[1] = 5;
        lista[2] = 7;

        System.out.println("Lista Ordenada Crescente:");
        bubbleSortCrescente(lista);

        for (int l:lista){
            System.out.println(l);
        }

        System.out.println("Lista Ordenada Decrescente:");
        bubbleSortDecrescente(lista);

        for (int l:lista){
            System.out.println(l);
        }

    }

    public static void bubbleSortCrescente(int lista[]) {
        int tmp; // variável auxiliar para efetuar a troca de valores

        // Laço externo: controla as passagens pela lista (custo n)
        for (int i = 0; i < lista.length; i++) {
            // Laço interno: compara pares adjacentes até a penúltima posição (custo n)
            for (int j = 0; j < lista.length - 1; j++) {
                // Se o elemento atual for maior que o próximo, troca ambos de lugar
                if (lista[j] > lista[j + 1]) {
                    tmp = lista[j];
                    lista[j] = lista[j + 1];
                    lista[j + 1] = tmp;
                }
            }
        }
    }

    public static void bubbleSortDecrescente(int lista[]) {
        int tmp;

        for (int i = 0; i < lista.length; i++) {
            for (int j = 0; j < lista.length - 1; j++) {
                // Inverte o operador para "<": empurra os menores valores para o fim
                if (lista[j] < lista[j + 1]) {
                    tmp = lista[j];
                    lista[j] = lista[j + 1];
                    lista[j + 1] = tmp;
                }
            }
        }
    }

}
