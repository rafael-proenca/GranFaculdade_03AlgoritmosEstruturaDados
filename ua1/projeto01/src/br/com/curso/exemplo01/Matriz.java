package br.com.curso.exemplo01;
import java.util.Scanner;

public class Matriz {
    // Matriz bidimensional de inteiros e sua dimensão (ordem n x n)
    public int[][] mat;
    public int ordem;

    // Construtor: aloca uma matriz quadrada de tamanho ordem x ordem
    public Matriz(int ordem) {
        this.ordem = ordem;
        mat = new int[ordem][ordem];
    }

    // Imprime todos os elementos da matriz
    // Complexidade: for externo (n) * for interno (n) * println (1) = O(n²)
    public void impMatriz() {
        for (int i = 0; i < ordem; i++) {          // custo: n
            for (int j = 0; j < ordem; j++) {      // custo: n
                System.out.println(mat[i][j]);     // custo: 1
            }
        }
    }

    // Lê todos os elementos da matriz via teclado
    // Complexidade: 1 + (n * n * 1) + 1 -> descartando constantes = O(n²)
    public void leMatriz() {
        System.out.println("digite os elementos da matriz de ordem " + ordem);
        Scanner in = new Scanner(System.in);       // custo: 1
        for (int i = 0; i < ordem; i++) {          // custo: n
            for (int j = 0; j < ordem; j++) {      // custo: n
                mat[i][j] = in.nextInt();          // custo: 1
            }
        }
        in.close();                                // custo: 1
    }
}