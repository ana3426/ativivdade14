package atividade14;

import java.util.Scanner;

public class exercicio_16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite um número inteiro: ");
        int numero = sc.nextInt();
        String resultado = (numero % 5 == 0) ? "Múltiplo de 5" : "Não é múltiplo de 5";
        System.out.println(resultado);
    }
}
