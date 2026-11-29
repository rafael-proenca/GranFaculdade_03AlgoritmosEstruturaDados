package br.com.curso.projeto02;

import java.util.Arrays;
import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {

        int lista[] = {8, 2, 5, 10, 300};

        // Teste Bubble Sort (impresso com for-each)
        System.out.println("Bubble Sort Crescente");
        BubbleSort.bubbleSortCrescente(lista);
        for (int elemento : lista)
            System.out.print(elemento + " ");
        System.out.println();

        System.out.println("Bubble Sort Decrescente");
        BubbleSort.bubbleSortDecrescente(lista);
        for (int elemento : lista)
            System.out.print(elemento + " ");
        System.out.println();

        // Teste Insertion Sort (impresso com for tradicional)
        System.out.println("Insertion Sort Crescente");
        InsertionSort.insertionSortCrescente(lista);
        for (int i = 0; i < lista.length; i++)
            System.out.print(lista[i] + " ");
        System.out.println();

        System.out.println("Insertion Sort Decrescente");
        InsertionSort.insertionSortDecrescente(lista);
        for (int i = 0; i < lista.length; i++)
            System.out.print(lista[i] + " ");
        System.out.println();

        // Teste Selection Sort (impresso com while)
        System.out.println("Selection Sort Crescente");
        int i = 0;
        SelectionSort.selectionSortCrescente(lista);
        while (i < lista.length) {
            System.out.print(lista[i] + " ");
            i++;
        }
        System.out.println();

        System.out.println("Selection Sort Decrescente");
        SelectionSort.selectionSortDecrescente(lista);
        i = 0;
        while (i < lista.length) {
            System.out.print(lista[i] + " ");
            i++;
        }

        // Vetor inicial fora de ordem com 22 inteiros
        int[] lista2 = {1000, 10, 21, 50, 22, 23, 80, 45, 54, 67, 2,
                       3, 4, 79, 84, 91, 8, 105, 113, 125, 131, 141};

        // Pré-requisito obrigatório: ordena o vetor em ordem crescente antes da busca binária
        Arrays.sort(lista2);

        // Exibe os índices encontrados para os valores 91 e 125 no vetor já ordenado
        System.out.println("posição elemento 91");
        System.out.println(BuscaBinaria.preparabuscaBinaria(lista2, 91));
        System.out.println("posição elemento 125");
        System.out.println(BuscaBinaria.preparabuscaBinaria(lista2, 125));

        /*

        FilaManual fila = new FilaManual();

         Scanner in = new Scanner(System.in);

        // Laço infinito controlado pela opção de saída (break)
        while (true) {
            System.out.println("Digite: I Inserir, A Atender, L Listar Fila e Qualquer Outra Letra Sair");
            String op = in.nextLine();

            if (op.equals("I")) {
                System.out.println("Digite o Nome da Pessoa");
                String nome = in.nextLine();
                fila.inserir(nome);
            } else if (op.equals("A")) {
                System.out.println("Próxima da Fila: " + fila.atender());
            } else if (op.equals("L")) {
                fila.listar();
            } else {
                // Encerra o laço para qualquer comando diferente de I, A ou L
                break;
            }
        }
        in.close();
         */

        /*
        
        Scanner in = new Scanner(System.in);

        // Lê o número inteiro cujo fatorial será calculado
        System.out.println("Digite um número inteiro:");
        int n = in.nextInt();
        in.close();

        // Invoca o método estático diretamente pela classe, sem instanciar objeto
        System.out.println("Fatorial Iterativo - " + FatorialIterativo.fat(n));
    
        // Invoca o método estático diretamente pela classe, sem instanciar objeto
        System.out.println("Fatorial Recursivo - " + FatorialRecursivo.fat(n));
        
       // Calcula e exibe de Fibonacci(1) até Fibonacci(n)
        for (int i = 1; i <= n; i++) {
            System.out.println("Fibonacci (" + i + ") = " + FibonacciRecursivo.fib(i));
        }
    
         // Imprime os n primeiros termos usando a abordagem iterativa
        for (int i = 1; i <= n; i++) {
            System.out.println("Fibonacci (" + i + ") = " + FibonacciIterativo.fib(i));
        }
        
        */
    }
}
