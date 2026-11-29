package br.com.curso.projeto02;

public class FibonacciIterativo {

    // Calcula o termo de Fibonacci com um único laço -> Complexidade O(n)
    public static int fib(int n) {
        int i = 1; // armazena termo anterior
        int j = 0; // armazena termo atual
        int t;     // variável temporária para a soma

        // Atualiza os valores iterativamente sem recalcular subproblemas
        for (int k = 1; k < n; k++) {
            t = i + j;
            i = j;
            j = t;
        }
        return j;
    }


}
