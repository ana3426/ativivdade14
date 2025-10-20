package atividade14;

import java.util.Scanner;

public class exercicio_20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite um número: ");
        int numero = sc.nextInt();
        String resultado = (numero % 2 == 0) ? "Par" : "Ímpar";
        System.out.println(resultado);
    }
}
