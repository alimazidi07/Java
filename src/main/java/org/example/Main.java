package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print(" سن خود را وارد کنید:");

        int age = input.nextInt();

        if (age < 0) {
            System.out.println("سن نمیتواند منفی باشد!!!");
        } else if (age < 7) {
            System.out.println("شما کودک هستید.");
        } else if (age < 19) {
            System.out.println("شما نوجوان هستید.");
        } else if (age < 35) {
            System.out.println("شما جوان هستید.");
        } else if (age < 60) {
            System.out.println("شما بزرگسال هستید.");
        } else if (age > 59) {
            System.out.println("شما سالمند هستید.");
        }
        input.close();
    }
}