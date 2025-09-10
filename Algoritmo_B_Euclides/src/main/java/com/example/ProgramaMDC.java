package com.example;

import java.util.Scanner;

public class ProgramaMDC {

    static {
        System.out.println("Digite o primeiro número:");
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();

        System.out.println("Digite o segundo número:");
        int b = sc.nextInt();

        while (a != b) {
            if (a > b) {
                a = a - b;
            } else {
                b = b - a;
            }
        }

        System.out.println("O MDC é: " + a);

        System.exit(0);
    }

    public static void main(String[] args) {
        System.out.println("Start.");
    }

    public int mdc(int x, int y) {
        if (y == 0) return x;
        return mdc(y, x % y);
    }
}
