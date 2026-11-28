package br.com.curso.exemplo01;

public class Lista {
    // Array fixo com 7 nomes não ordenados
    String[] lista = {"Lila", "Antonio", "Clara", "Miguel", "João", "Ariane", "Ana"};

    // Retorna true se encontrar o nome na lista ou false caso contrário
    // Pior caso: O(n), pois pode precisar percorrer todos os elementos
    public boolean buscar(String nome) {
        // Laço for-each: a cada iteração, "aux" recebe o próximo nome do array "lista"
        for (String aux : lista) {
            // Compara o conteúdo das Strings usando o método equals()
            if (aux.equals(nome)) {
                return true; // Encerra imediatamente ao encontrar
            }
        }
        // Se terminou o laço sem achar, o nome não existe na lista
        return false;
    }
}