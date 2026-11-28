package br.com.curso.exemplo01;

public abstract class Pessoa {

    // Atributo público: pode ser acessado diretamente por outras classes
    public String nome;
    // Atributos privados: protegidos; acessíveis apenas pelos métodos da própria
    // classe
    private String telefone;
    private int idade;

    // Método construtor: inicializa o objeto com os valores recebidos por parâmetro
    public Pessoa(String nome, String telefone, int idade) {
        this.nome = nome;
        this.telefone = telefone;
        this.idade = idade;
    }

    // Método estudar sem parâmetros
    public void estudar() {
        System.out.println("Estudando");
    }

    // Sobrecarga do método estudar: mesmo nome, mas recebe uma String como
    // parâmetro
    public void estudar(String disciplina) {
        System.out.println("Estudando " + disciplina);
    }

    // Getters (retornam valores) e Setters (alteram valores)
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        // Só atualiza o atributo interno se o valor informado for válido (maior que
        // zero).        
        // O conceito de encapsulamento consiste em proteger detalhes internos do código paraque só sejam acessíveis de maneira controlada. 
        if (idade > 0) {
            this.idade = idade;
        }
    }

    // Sobrescreve o método toString() de Object para retornar uma representação
    // legível
    public String toString() {
        return "Pessoa [nome=" + nome + ", telefone=" + telefone + ", idade=" + idade + "]";
    }

}
