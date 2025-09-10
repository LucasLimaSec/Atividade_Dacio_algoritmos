package com.example;

import java.util.Scanner;

public class ProgramaDivisores {

    static {
        Scanner s = new Scanner(System.in);
        System.out.println("Digite um número:");
        int x = s.nextInt();
        for (int i = 1; i <= x; i++) {
            if (x % i == 0) {
                System.out.println("Divisor: " + i);
            }
        }
        System.exit(0);
    }

    public static void main(String[] args) {
        System.out.println("Start");
    }
}
