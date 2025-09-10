package com.example;

import java.util.Scanner;

public class Combinatoria {

    static {
        Scanner x = new Scanner(System.in);
        System.out.println("Digite o valor de n:");
        int n = x.nextInt();

        System.out.println("Digite o valor de k:");
        int k = x.nextInt();

        if (n >= k) {
            System.out.println("Erro! n deve ser menor que k.");
            System.exit(1);
        }

        int fatN = 1;
        for (int i = 1; i <= n; i++) {
            fatN *= i;
        }

        int fatK = 1;
        for (int i = 1; i <= k; i++) {
            fatK *= i;
        }

        int fatKmenorN = 1;
        for (int i = 1; i <= (k - n); i++) {
            fatKmenorN *= i;
        }

        int resultado = fatK / (fatN * fatKmenorN);

        System.out.println("Combinatória de " + n + " elementos tomados de " + k + " em " + k + ": " + resultado);

        System.exit(0);
    }

    public static void main(String[] args) {
        System.out.println("Start.");
    }

    public static int fatorial(int x) {
        if (x <= 1) return 1;
        return x * fatorial(x - 1);
    }

    public static int combinatoria(int n, int k) {
        return fatorial(k) / (fatorial(n) * fatorial(k - n));
    }
}
