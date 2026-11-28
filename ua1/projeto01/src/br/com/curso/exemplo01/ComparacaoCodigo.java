package br.com.curso.exemplo01;

public class ComparacaoCodigo {

    private int k;

    // Três laços "for" aninhados: n * n * n = n³ -> Complexidade: O(n³)
    public void metodoA() {
        k = 0;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 2; j++) {
                for (int m = 0; m < 2; m++) {
                    k++;
                }
            }
        }
        System.out.println("Metodo A - etapas => 3x2x2 = " + k +" Complexidade: O(n³)");
    }

    // Dois laços aninhados (n * n = n²) + um laço no mesmo nível (+ n)
    // Expressão: n² + n -> prevalece o maior expoente -> Complexidade: O(n²)
    public void metodoB() {
        k=0;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 2; j++) {
                k++;
            }
        }
        for (int m = 0; m < 2; m++) {
            k++;
        }
        System.out.println("Metodo B - etapas => 3x2+2 = " + k +" Complexidade: O(n²)");
    }

    // Três laços no mesmo nível (sequenciais): n + n + n = 3n
    // Ignora-se o multiplicador constante 3 -> Complexidade: O(n) [Mais eficiente]
    public void metodoC() {
        k=0;
        for (int i = 0; i < 3; i++) {
            k++;
        }
        for (int m = 0; m < 2; m++) {
            k++;
        }
        for (int j = 0; j < 2; j++) {
            k++;
        }
        System.out.println("Metodo C - etapas => 3+2+2 = " + k + " Complexidade: O(n) [Mais eficiente]");
    }

}
