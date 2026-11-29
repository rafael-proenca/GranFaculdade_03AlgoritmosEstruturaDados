package br.com.curso.projeto02;

public class FibonacciRecursivo {

    public static int fib(int n) {
        // Prioriza o caso geral (mais frequente) no bloco if
        if (n != 1 && n != 2)
            return fib(n - 1) + fib(n - 2);
        else
            return 1;
    }

}
