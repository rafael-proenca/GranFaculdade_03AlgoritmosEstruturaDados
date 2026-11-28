package br.com.curso.exemplo01;

import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {
        Aluno aluno;
        Professor professor;
        // ex1
        System.out.println("Digite a opção desejada");
        System.out.println("1 - Somar dois números");
        System.out.println("2 - Manipular string");
        System.out.println("3 - Converter entre bases");
        System.out.println("4 - Instanciar classe");
        System.out.println("5 - if else");
        System.out.println("6 - loop for, while e do while");
        System.out.println("7 - interfaces");
        System.out.println("8 - complexidade linear");
        System.out.println("9 - complexidade quadrática");
        System.out.println("10 - For each - complexidade linear");
        System.out.println("11 - Comparando três métodos");
        System.out.println("12 - Erros");

        // Cria um objeto Scanner conectado à entrada padrão do sistema (teclado)
        Scanner opcao = new Scanner(System.in);
        // bloco para escolher o que fazer
        switch (opcao.nextInt()) {
            case 1:
                // ex1
                somar();
                break;
            case 2:
                // ex2
                manipulaString();
                break;
            case 3:
                // ex2
                conversorBase();
                break;
            case 4:
                /*
                 * // a classe pessoa é agora abstrata. é a classe mae de alunos. portanto não
                 * pode ser instanciada diretamente
                 * // (se tiver o abstract). Somente alunos (extesnds) isso é herança
                 * 
                 * // O operador "new" aciona o construtor de Pessoa e cria o objeto p1 na
                 * memória
                 * Pessoa p1 = new Pessoa("João", "2345", 37);
                 * // A partir de p1., a classe Principal vê diretamente "nome" (public),
                 * // mas só acessa "telefone" e "idade" (private) via getters e setters.
                 * System.out.println(p1.toString());
                 * Pessoa p2 = new Pessoa("Maria", "6789", 24);
                 * Pessoa p3 = new Pessoa("Marta", "91011", 23);
                 * System.out.println(p2.toString());
                 * System.out.println(p3.toString());
                 */
                aluno = new Aluno("Maria", "6789", 24, "mdfsd334");
                System.out.println(aluno.toString());// método herdado
                System.out.printf("matricula do aluno %s \n", aluno.getMatricula());
                professor = new Professor("Pedro", "6789", 24);
                System.out.println(professor.toString());// método herdado

                // método herdado e superposto
                aluno.estudar("JAVA");

                break;
            case 5:
                aluno = new Aluno("Rodrigo", "6789", 24, "mdfsd334");
                aluno.media();

            case 6:
                professor = new Professor("Girafalles", "6789", 24);
                professor.chamadaTurmaA();
                professor.chamadaTurmaB();
                professor.chamadaTurmaC();
            case 7:
                Aviao av = new Aviao();
                av.voar();
                Helicoptero hel = new Helicoptero();
                hel.decolar();
            case 8:
                complexidadeLinear();
            case 9:
                // Cria uma matriz quadrada 2x2 (4 elementos ao todo)
                Matriz m = new Matriz(2);

                // Lê os 4 inteiros digitados pelo usuário
                m.leMatriz();

                // Imprime os 4 inteiros armazenados, um por linha
                m.impMatriz();
            case 10:
                Scanner in = new Scanner(System.in);

                // Solicita e lê o nome que será procurado
                System.out.println("Digite o nome que deseja encontrar:");
                String nome = in.nextLine();

                // Instancia a lista
                Lista l = new Lista();

                // Operador ternário: se l.buscar(nome) for true imprime "Achou", senão "Não
                // Achou"
                System.out.println(l.buscar(nome) ? "Achou" : "Não Achou");
                in.close();

            case 11:
                ComparacaoCodigo cc = new ComparacaoCodigo();
                cc.metodoA();
                cc.metodoB();
                cc.metodoC();
                case 12:
                    TesteErros te = new TesteErros();
                    System.out.println("teste erro divisao");
                    te.testeErro();
                    System.out.println("teste erro escrita");
                    te.testeErroEscrita();
                    

            default:
                // code block
        }

    }

    // função estática: pode ser chamada sem criar classe

    public static void somar() {

        // Declaração de três variáveis primitivas do tipo inteiro
        int a, b, res;

        // Cria um objeto Scanner conectado à entrada padrão do sistema (teclado)
        Scanner in = new Scanner(System.in);

        // Entrada: lê dois números inteiros informados pelo usuário
        System.out.println("digite um número");
        a = in.nextInt();

        System.out.println("digite outro número");
        b = in.nextInt();
        in.close();
        // Processamento: realiza a soma dos dois valores
        res = a + b;

        // Saída: exibe o resultado no console
        System.out.printf("a soma é : %d \n", res);

    }

    public static void manipulaString() {
        // Declara uma variável do tipo de referência String
        String nome;

        System.out.println("digite nome e sobrenome com espaço entre eles");

        Scanner in = new Scanner(System.in);

        // Lê a linha inteira digitada pelo usuário (incluindo espaços)
        nome = in.nextLine();
        in.close();

        // O método split(" ") divide o texto nos espaços e guarda cada parte em um
        // array
        // Ex.: "Igor Ries" -> separa[0] = "Igor", separa[1] = "Ries"
        String[] separa = nome.split(" ");

        System.out.println("resposta esperada");

        // Converte o sobrenome (índice 1) para maiúsculas e concatena com o primeiro
        // nome (índice 0)
        System.out.println(separa[1].toUpperCase() + ", " + separa[0]);
    }

    public static void conversorBase() {
        // Declara variável usando o tipo de referência Integer
        Integer n1;

        System.out.println("digite um numero");

        Scanner in = new Scanner(System.in);

        // Lê um valor inteiro do usuário
        n1 = in.nextInt();

        // Exibe o número original na base decimal
        System.out.println("Decimal:" + n1);

        // Converte para hexadecimal usando método estático e coloca as letras em
        // maiúsculas
        System.out.println("Hexadecimal:" + Integer.toHexString(n1).toUpperCase());

        // Converte para base octal usando método estático
        System.out.println("Octal:" + Integer.toOctalString(n1));

        // Converte para base binária usando método estático
        System.out.println("Binário:" + Integer.toBinaryString(n1));

        // Fecha o recurso Scanner para liberar memória
        in.close();
    }

    public static void complexidadeLinear() {
        // Laço for: executa n vezes -> custo n
        for (int n = 0; n < 100; n++) {
            // Comando de seleção if dentro do for -> custo 1
            if (n % 2 == 0) {
                // Comando de escrita dentro do if -> custo 1
                System.out.println(n);
            }
        }
        // Complexidade total no pior caso: n * 1 * 1 = O(n)
    }

    public void complexidadeQuadratica() {
        // Laço for: executa n vezes -> custo n
        for (int n = 0; n < 100; n++) {
            // Comando de seleção if dentro do for -> custo 1
            if (n % 2 == 0) {
                // Comando de escrita dentro do if -> custo 1
                System.out.println(n);
            }
        }
        // Complexidade total no pior caso: n * 1 * 1 = O(n)
    }

}
