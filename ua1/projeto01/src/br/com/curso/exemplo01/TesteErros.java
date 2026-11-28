package br.com.curso.exemplo01;

import java.util.Scanner;

// Importações necessárias para escrita em arquivos e tratamento de I/O
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class TesteErros {

    public void testeErro() {
        // Bloco try: tenta executar a leitura e a divisão normalmente
        try {
            Scanner in = new Scanner(System.in);
            System.out.println("digite o numerador da divisão");
            int n1 = in.nextInt();
            System.out.println("digite o denominador da divisão");
            int n2 = in.nextInt();

            // Se n2 for 0, lança ArithmeticException (exceção unchecked)
            int res = n1 / n2;

            System.out.println(res);
            in.close();
            // Bloco catch: captura qualquer Exception disparada dentro do try
        } catch (Exception e) {
            // System.err imprime na saída padrão de erros (geralmente em vermelho na IDE)
            System.err.println("Exceção");
            // Exibe o rastreamento completo da pilha do erro para depuração
            e.printStackTrace();
            // Bloco finally: executa obrigatoriamente, com ou sem erro
        } finally {
            System.out.println("Irá Rodar");
        }

    }

    public void testeErroEscrita() {
        FileWriter fw;

        // O compilador OBRIGA o bloco try-catch (ou throws) porque FileWriter lança
        // IOException (checked)
        try {
            // Abre (ou cria) o arquivo de texto no caminho especificado
            fw = new FileWriter("c:/teste/log.txt");

            // Envolve o FileWriter em um BufferedWriter para escrita mais eficiente
            BufferedWriter bw = new BufferedWriter(fw);

            // Escreve a palavra "Faculdade" e adiciona uma quebra de linha
            bw.write("Faculdade");
            bw.newLine();

            // Fecha os fluxos de escrita para gravar os dados no disco e liberar recursos
            bw.close();
            fw.close();
        } catch (IOException e) {
            // Caso o diretório não exista ou falte permissão, exibe o detalhe do erro
            e.printStackTrace();
        }
    }

}
