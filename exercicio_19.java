package atividade14;

import java.util.Scanner;

public class exercicio_19 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite o número de horas trabalhadas: ");
        double horas = sc.nextDouble();
        System.out.print("Digite o valor por hora: ");
        double valorHora = sc.nextDouble();
        double salario = horas * valorHora;
        String resultado = (salario > 2000) ? "Salário bom" : "Salário ruim";
        System.out.println(resultado);
    }
}
