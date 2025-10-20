package atividade14;

import java.util.Scanner;

public class exercicio_04 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite a temperatura em Celsius: ");
        double temperaturaCelsius = sc.nextDouble();
        if (temperaturaCelsius < 18) {
            System.out.println("Frio");
        } else {
            System.out.println("Quente");
        }
    }
}
