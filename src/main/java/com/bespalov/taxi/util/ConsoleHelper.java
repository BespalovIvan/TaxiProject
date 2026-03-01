package com.bespalov.taxi.util;

import java.util.InputMismatchException;
import java.util.Scanner;

public class ConsoleHelper {
    private static final Scanner SCANNER = new Scanner(System.in);

    public int readInt(String message) {
        System.out.println(message);
        int result;
        while (true) {
            try {
                result = SCANNER.nextInt();
                SCANNER.nextLine();
                break;
            } catch (InputMismatchException e) {
                System.out.println("Ошибка! Введите целое число.");
                SCANNER.nextLine();
            }
        }
        return result;
    }

    public String readString(String message) {
        System.out.println(message);
        return SCANNER.nextLine();
    }

    public double readDouble(String message) {
        System.out.println(message);
        double distance;
        while (true) {
            try {
                distance = SCANNER.nextDouble();
                SCANNER.nextLine();
                break;
            } catch (InputMismatchException e) {
                System.out.println("Ошибка! Введите дробное число через запятую!");
                SCANNER.nextLine();
            }
        }
        return distance;
    }
}