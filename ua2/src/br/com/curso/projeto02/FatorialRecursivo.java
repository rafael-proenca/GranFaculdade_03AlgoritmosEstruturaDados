package br.com.curso.projeto02;

public class FatorialRecursivo {
    public static int fat(int n) {
        // Coloca o caso geral (mais frequente) diretamente na condição do if
        if (n != 1) {
            return n * fat(n - 1);
        } else {
            // Caso base no else (executado apenas no fim da recursão)
            return 1;
        }
    }
}
