package br.com.curso.exemplo01;

public class No {
  // Valor inteiro armazenado no nó
    int valor;
    // Ponteiros para a subárvore esquerda (valores menores) e direita (valores maiores)
    No esq;
    No dir;

    // Construtor: inicializa o nó atribuindo o valor recebido
    public No(int valor) {
        this.valor = valor;
        this.esq = null;
        this.dir = null;
    }
}
