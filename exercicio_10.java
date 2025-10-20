package atividade14;

import java.util.Scanner;

public class exercicio_10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite um número: ");
        int num = sc.nextInt();
        String resultado = (num % 3 == 0) ? "Divisível" : "Não divisível";
        System.out.println(resultado);
    }
}
