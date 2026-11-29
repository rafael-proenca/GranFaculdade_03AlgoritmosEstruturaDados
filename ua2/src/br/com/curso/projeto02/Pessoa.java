package br.com.curso.projeto02;


public class Pessoa {
    // Atributos privados encapsulados
    private String nome;
    private int idade;

    // Construtor para inicializar nome e idade
    public Pessoa(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    // Formata a exibição legível do objeto quando impresso no console
    public String toString() {
        return "Pessoa [nome=" + nome + ", idade=" + idade + "]";
    }
}