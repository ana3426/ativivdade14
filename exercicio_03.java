package atividade14;

import java.util.Scanner;

public class exercicio_03 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite um número inteiro: ");
        int numero = scanner.nextInt();
        String resultado = (numero > 0) ? "Positivo" : ((numero < 0) ? "Negativo" : "É zero");
        System.out.println("O número " + numero + " é: " + resultado);
    }
}

