package br.com.curso.projeto02;

public class FilaManual {

    // Ponteiro para o início da fila -> permite atender() em O(1)
    private No primeiro;
    // Ponteiro para o fim da fila -> permite inserir() em O(1)
    private No ultimo;

    // Insere um novo elemento no final da fila
    public void inserir(String elemento) {
        No novo = new No();
        novo.elemento = elemento;

        if (primeiro != null) {
            // Se a fila já tem elementos, encadeia o novo após o último atual
            ultimo.prox = novo;
            ultimo = novo;
        } else {
            // Se a fila está vazia, o novo nó é simultaneamente o primeiro e o último
            primeiro = novo;
            ultimo = novo;
        }
    }

    // Remove e retorna o primeiro elemento da fila (FIFO)
    public String atender() {
        if (primeiro != null) {
            String elemento = primeiro.elemento;
            primeiro = primeiro.prox; // o segundo elemento passa a ser o primeiro
            return elemento;
        } else {
            return null; // retorna null se a fila estiver vazia
        }
    }

    // Percorre e imprime todos os elementos da fila do início até null -> O(n)
    public void listar() {
        No aux = primeiro;
        while (aux != null) {
            System.out.println(aux.elemento);
            aux = aux.prox; // avança para o próximo nó
        }
    }

}
