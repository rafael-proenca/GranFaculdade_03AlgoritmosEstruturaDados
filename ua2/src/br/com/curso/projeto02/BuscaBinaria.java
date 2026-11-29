package br.com.curso.projeto02;

public class BuscaBinaria {

    // Método auxiliar que inicia a busca cobrindo toda a extensão do vetor (0 até length - 1)
    public static int preparabuscaBinaria(int[] lista, int elemento) {
        return buscaBinaria(lista, 0, lista.length - 1, elemento);
    }

    // Executa a busca binária recursivamente -> Complexidade O(log2 n)
    public static int buscaBinaria(int[] lista, int menor, int maior, int elemento) {
        // Calcula o índice central da sublista atual
        int indexMetade = (maior + menor) / 2;
        int elementoComp = lista[indexMetade];

        // Caso base 1: os limites se cruzaram -> elemento não existe na lista
        if (menor > maior)
            return -1;
        // Caso base 2: encontrou exatamente o elemento procurado
        else if (elementoComp == elemento)
            return indexMetade;
        // Caso geral 1: o meio é menor que o alvo -> busca somente na metade direita
        else if (elementoComp < elemento)
            return buscaBinaria(lista, indexMetade + 1, maior, elemento);
        // Caso geral 2: o meio é maior que o alvo -> busca somente na metade esquerda
        else
            return buscaBinaria(lista, menor, indexMetade - 1, elemento);
    }

}
