package br.com.curso.projeto02;

public class FatorialIterativo {

    // Calcula o fatorial de forma linear utilizando laço for
    public static int fat(int n) {
        int res = n; // inicia o acumulador com o próprio valor de n

        // Multiplica sucessivamente por (n - 1), (n - 2), ..., até 2
        for (int i = n - 1; i > 1; i--) {
            res *= i; // equivalente a res = res * i
        }
        return res;
    }

}
