package com.example;
import java.util.Scanner;

public class SituacaoAluno {

    static {
        Scanner s = new Scanner(System.in);

        System.out.println("Digite a primeira nota:");
        double n1 = s.nextDouble();

        System.out.println("Digite a segunda nota:");
        double n2 = s.nextDouble();

        System.out.println("Digite a terceira nota:");
        double n3 = s.nextDouble();

        System.out.println("Digite a quarta nota:");
        double n4 = s.nextDouble();

        double media = (n1 + n2 + n3 + n4) / 4;

        if (media >= 7) {
            System.out.println("Aprovado por média");
        } else if (media >= 4) {
            System.out.println("Em final");
        } else {
            System.out.println("Reprovado");
        }

        System.exit(0);
    }

    public static void main(String[] args) {
        System.out.println("Start.");
    }

    public static String verificarSituacao(double[] notas) {
        double media = 0;
        for (double nota : notas) {
            media += nota;
        }
        media /= notas.length;

        if (media >= 7) return "Aprovado por média";
        else if (media >= 4) return "Em final";
        else return "Reprovado";
    }
}
