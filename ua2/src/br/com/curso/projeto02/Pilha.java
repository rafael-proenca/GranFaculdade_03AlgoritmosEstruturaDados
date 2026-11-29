package br.com.curso.projeto02;

import java.util.LinkedList;

public class Pilha {
    // LIFO - Last In First Out

public static void main(String[] args) {
    LinkedList<String> pilha = new LinkedList<String>();

        // Registra os itens coletados na ordem em que foram encontrados
        pilha.push("Item 1");
        pilha.push("Item 2");
        pilha.push("Item 3");
        pilha.push("Item 4");
        pilha.push("Item 5");

        int tam = pilha.size();

        // Remove e utiliza os itens do mais recente (topo) ao mais antigo
        for (int i = 0; i < tam; i++) {
            System.out.println(pilha.pop());
        }
    }

}
