package br.com.curso.exemplo01;

public class Professor extends Pessoa {

    public Professor(String nome, String telefone, int idade) {
        super(nome, telefone, idade);
    }

    // Sobrescreve o método toString() de Object para retornar uma representação
    // legível
    public String toString() {
        return "Turma do professor: " + nome;// não pode trazer telefone e idade pois são private!!!
    }

    public void chamadaTurmaA() {
        System.out.println("Turma A");

        Aluno[] listAlunosA = { new Aluno("Maria", "6789", 24, "mdfsd334"),
                new Aluno("Pedro", "1234", 25, "12cvre"),
                new Aluno("Lucas", "5678", 26, "ascfq13")
        };

        for (int i = 0; i < listAlunosA.length; i++) {
            System.out.println("Aluno: " + i + " - " + listAlunosA[i].getNome() + " - Matrícula: "
                    + listAlunosA[i].getMatricula());
        }

    }

    public void chamadaTurmaB() {
        System.out.println("Turma B");

        Aluno[] listAlunosB = { new Aluno("Kiko", "6789", 24, "mdfsd334"),
                new Aluno("Chaves", "1234", 25, "12cvre"),
                new Aluno("Chiquinha", "5678", 26, "ascfq13")
        };

        int i = 0;
        while (i < listAlunosB.length) {
            System.out.println("Aluno: " + i + " - " + listAlunosB[i].getNome() + " - Matrícula: "
                    + listAlunosB[i].getMatricula());
            i++;
        }

    }

    public void chamadaTurmaC() {
        System.out.println("Turma C");

        Aluno[] listAlunosC = { new Aluno("Du", "6789", 24, "mdfsd334"),
                new Aluno("Dudu", "1234", 25, "12cvre"),
                new Aluno("Edu", "5678", 26, "ascfq13")
        };

        int i = 0;
        do {
            System.out.println("Aluno: " + i + " - " + listAlunosC[i].getNome() + " - Matrícula: "
                    + listAlunosC[i].getMatricula());
            i++;
        } while (i < listAlunosC.length);

    }

}
