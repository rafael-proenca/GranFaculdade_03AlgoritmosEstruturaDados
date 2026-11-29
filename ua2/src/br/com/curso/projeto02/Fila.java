package br.com.curso.projeto02;

import java.util.LinkedList;

public class Fila {

    //FIFO - First In First Out

    public static void main(String[] args) {
        LinkedList<String> fila = new LinkedList<String>();

        // Inserção conforme o horário de chegada ao consultório
        fila.add("Núbia");      // 7:00
        fila.add("Miguel");     // 7:10
        fila.add("Stella");     // 7:20
        fila.add("Igor");       // 7:30
        fila.add("Diogo");      // 7:40
        fila.add("André");      // 7:50
        fila.add("Alexandre");  // 8:00

        int tam = fila.size();

        // Retira e exibe cada paciente pelo início da fila
        for (int i = 0; i < tam; i++) {
            System.out.println(fila.getFirst());
            fila.removeFirst();
        }
    }

}
