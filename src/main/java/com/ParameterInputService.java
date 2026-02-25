package com;

import java.util.InputMismatchException;
import java.util.Scanner;

public class ParameterInputService {
    public static final double EPSILON = 1e-8; // 10^-8
    private static final int N_STUDENT = 33;
    public static final int MIN_PARAM = -100 - N_STUDENT; // -133
    public static final int MAX_PARAM = 100 + N_STUDENT;  // 133

    private Scanner scanner;

    public ParameterInputService(Scanner scanner) {
        this.scanner = scanner;
    }

    /**
     * Перевіряє, чи значення знаходиться в допустимому діапазоні
     */
    public void checkRange(int value, String paramName) throws InputMismatchException {
        if (value < MIN_PARAM || value > MAX_PARAM) {
            throw new InputMismatchException(
                    "Параметр " + paramName + " (" + value + ") знаходиться поза допустимим діапазоном [" + MIN_PARAM + "; " + MAX_PARAM + "]. " +
                            "Дія з виправлення: Введіть ціле число в межах [" + MIN_PARAM + "; " + MAX_PARAM + "]."
            );
        }
    }

    /**
     * Читає ціле число з клавіатури з валідацією
     */
    public int readInt(String prompt, String paramName) {
        while (true) {
            System.out.print(prompt);
            try {
                if (!scanner.hasNextInt()) {
                    String input = scanner.next();
                    throw new InputMismatchException(
                            "Некоректний формат вхідних даних. Введено: \"" + input + "\". Очікувалося ціле число. " +
                                    "Дія з виправлення: Спробуйте ввести ціле число, що належить діапазону [" + MIN_PARAM + "; " + MAX_PARAM + "]."
                    );
                }
                int value = scanner.nextInt();
                checkRange(value, paramName);
                return value;
            } catch (InputMismatchException e) {
                System.out.println("Помилка введення: " + e.getMessage());
                if (!e.getMessage().contains("знаходиться поза допустимим діапазоном")) {
                    if (scanner.hasNextLine()) {
                        scanner.nextLine();
                    }
                }
            }
        }
    }

    /**
     * Читає параметри для першої прямої (канонічне рівняння)
     */
    public int[] readLine1Parameters() {
        System.out.println("\n--- Введення параметрів для Прямої 1 (Канонічне рівняння (3): (x - x0)/l = (y - y0)/m) ---");
        int x0_1 = readInt("Задайте x0_1: ", "x0_1");
        int y0_1 = readInt("Задайте y0_1: ", "y0_1");
        int l_1 = readInt("Задайте l_1 (l != 0): ", "l_1");
        int m_1 = readInt("Задайте m_1 (m != 0): ", "m_1");
        return new int[]{x0_1, y0_1, l_1, m_1};
    }

    /**
     * Читає параметри для другої прямої (рівняння у відрізках)
     */
    public int[] readLine2Parameters() {
        System.out.println("\n--- Введення параметрів для Прямої 2 (Рівняння у відрізках (4): x/a1 + y/b1 = 1) ---");
        int a_2 = readInt("Задайте a_2 (a != 0): ", "a_2");
        int b_2 = readInt("Задайте b_2 (b != 0): ", "b_2");
        return new int[]{a_2, b_2};
    }

    /**
     * Читає параметри для третьої прямої (рівняння у відрізках)
     */
    public int[] readLine3Parameters() {
        System.out.println("\n--- Введення параметрів для Прямої 3 (Рівняння у відрізках (4): x/a2 + y/b2 = 1) ---");
        int a_3 = readInt("Задайте a_3 (a != 0): ", "a_3");
        int b_3 = readInt("Задайте b_3 (b != 0): ", "b_3");
        return new int[]{a_3, b_3};
    }

    /**
     * Перевіряє, що пари (a2, b2) та (a3, b3) не співпадають
     */
    public void validateLine2And3Pairs(int a_2, int b_2, int a_3, int b_3) throws IllegalArgumentException {
        if (a_2 == a_3 && b_2 == b_3) {
            throw new IllegalArgumentException(
                    "Помилка вхідних даних: Пари (a2, b2) та (a3, b3) повинні бути неспівпадаючими (вимога завдання). " +
                            "Дія з виправлення: Введіть різні значення для хоча б одного параметра."
            );
        }
    }

    /**
     * Отримує допустимий діапазон параметрів
     */
    public static String getParameterRange() {
        return "[" + MIN_PARAM + "; " + MAX_PARAM + "]";
    }
}
