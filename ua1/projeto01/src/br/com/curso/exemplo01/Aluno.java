package br.com.curso.exemplo01;

import java.util.Scanner;

public class Aluno extends Pessoa{
    private String matricula; // atributo opcional específico de Aluno

    // Construtor de Aluno repassando os dados obrigatórios para Pessoa
    public Aluno(String nome, String telefone, int idade, String matricula) {
        super(nome, telefone, idade); // chama public Pessoa(nome, telefone, idade)
        this.matricula = matricula;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public void media(){
         // Declara variáveis decimais para duas notas e a média
        float n1, n2, media;
        Scanner in = new Scanner(System.in);

        // Lê as duas notas digitadas pelo usuário
        System.out.println("digite a nota 1");
        
        n1 = in.nextFloat();
        System.out.println("digite a nota 2");
        n2 = in.nextFloat();

        // Calcula a média aritmética
        media = (n1 + n2) / 2;

        // Verifica se a média atingiu o critério mínimo de aprovação
        if (media >= 7 && media<=10) {
            System.out.println("Aprovado");
        } else if (media<7 && media >=3) {
            System.out.println("Prova Final");
        } else if (media > 10 || media<0 ) {
            System.out.println("Erro de nota!");
        } else {
            System.out.println("REPROVADO!!!!!!!!!!!!!!!!!!!!!!!!!!");
        }

        in.close();
    
    }

}
