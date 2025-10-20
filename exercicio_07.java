package atividade14;

import java.util.Scanner;

public class exercicio_07 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite o salário: ");
        double salario = sc.nextDouble();
        double imposto = (salario > 5000) ? salario * 0.20 : salario * 0.10;
        System.out.println("Imposto: R$ " + imposto);
    }
}
