package atividade14;

import java.util.Scanner;

public class exercicio_17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite a temperatura: ");
        double temp = sc.nextDouble();
        String resultado = (temp > 30) ? "Quente" : "Frio";
        System.out.println(resultado);
    }
}
