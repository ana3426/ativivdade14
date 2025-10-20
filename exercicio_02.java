package atividade14;

import java.util.Scanner;

public class exercicio_02 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite um número inteiro: ");
        int numero = scanner.nextInt();
        String resultado = (numero > 0) ? "O número é positivo" : (numero < 0) ? "O número é negativo" : "O número é zero";
        System.out.println(resultado);
    }
    }
