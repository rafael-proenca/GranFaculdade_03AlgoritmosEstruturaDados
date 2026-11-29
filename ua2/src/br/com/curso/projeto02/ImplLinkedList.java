package br.com.curso.projeto02;

import java.util.Iterator;
import java.util.LinkedList;

public class ImplLinkedList {

    public static void main(String[] args) {
        // Cria uma lista encadeada dinâmica (não precisa definir tamanho inicial)
        LinkedList<String> lista = new LinkedList<String>();

        // Cada chamada add() aloca apenas a memória necessária para o novo nó
        lista.add("Igor");
        lista.add("Diogo");
        lista.add("André");
        lista.add("Alexandre");
        lista.add("Pellon");
        lista.add("Daniel");
        lista.add("Custódio");
        lista.add("Mirela");
        lista.add("Amanda");
        lista.add("Gabriel");
        lista.add("Iolanda");

        // Iterator tipado (<String>): dispensa casting manual no método next()
        Iterator<String> i = lista.iterator();
        while (i.hasNext()) {
            System.out.println(i.next());
        }
    }

}
