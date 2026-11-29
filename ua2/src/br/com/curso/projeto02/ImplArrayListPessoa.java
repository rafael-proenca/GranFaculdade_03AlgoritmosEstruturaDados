package br.com.curso.projeto02;

import java.util.ArrayList;

public class ImplArrayListPessoa {

    public static void main(String[] args) {
        // Declara um ArrayList tipado para armazenar instâncias da classe Pessoa
        ArrayList<Pessoa> lista = new ArrayList<Pessoa>(10);

        // Instancia e adiciona quatro objetos Pessoa diretamente na lista
        lista.add(new Pessoa("Igor", 30));
        lista.add(new Pessoa("Diogo", 23));
        lista.add(new Pessoa("André", 34));
        lista.add(new Pessoa("Alexandre", 23));

        // O laço for-each percorre todos os itens com o mesmo efeito do Iterator, sem
        // casting
        for (Pessoa pessoa : lista) {
            System.out.println(pessoa.getNome()); // invoca automaticamente pessoa.toString()
        }

    }
}
