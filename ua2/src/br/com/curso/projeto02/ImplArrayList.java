package br.com.curso.projeto02;

import java.util.ArrayList;
import java.util.Iterator;

public class ImplArrayList {
      public static void main(String[] args) {
        // Cria uma lista sequencial dinâmica com capacidade inicial de 10 elementos
        ArrayList<String> lista = new ArrayList<String>(10);

        // Insere 11 elementos: ao adicionar o 11º ("Iolanda"), o ArrayList realoca a memória internamente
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

        // Obtém um iterador para percorrer a lista sequencialmente
        Iterator it = lista.iterator();

        // Enquanto existir um próximo elemento na coleção
        while (it.hasNext()) {
            // Faz casting do retorno genérico (Object) para String
            String aux = (String) it.next();
            System.out.println(aux);
        }
    }

}
