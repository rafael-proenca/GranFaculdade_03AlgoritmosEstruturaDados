package br.com.curso.projeto02;

public class ImplArray {

    public static void main(String[] args) {
        // Reserva um espaço contíguo fixo de 10 posições (índices 0 a 9)
        String[] aStr = new String[10];

        // Preenche todas as 10 posições disponíveis
        aStr[0] = "Diogo";
        aStr[1] = "Igor";
        aStr[2] = "Núbia";
        aStr[3] = "Adriano";
        aStr[4] = "Stella";
        aStr[5] = "Iolanda";
        aStr[6] = "Miguel";
        aStr[7] = "André";
        aStr[8] = "Elaine";
        aStr[9] = "Pellon";

        for (String elem:aStr){
            System.out.println(elem);
        }
       
        // Tentativa de inserir o 11º elemento (índice 10): estoura o limite do array
        aStr[10] = "Thiago"; // dispara ArrayIndexOutOfBoundsException
    }

}
