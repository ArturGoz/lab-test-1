package com;

import java.util.Scanner;

public class LineIntersectionApp {

    public static void main(String[] args) {
        System.out.println("Лабораторна робота №1: Взаємне розміщення трьох прямих (Артур Гоздецький, 3,4,4)");
        System.out.println("Допустимий діапазон цілочисельних параметрів: " + ParameterInputService.getParameterRange());

        try (Scanner scanner = new Scanner(System.in)) {
            // Створення сервісу введення параметрів
            ParameterInputService inputService = new ParameterInputService(scanner);

            // Введення параметрів для трьох прямих
            int[] line1Params = inputService.readLine1Parameters();
            int[] line2Params = inputService.readLine2Parameters();
            int[] line3Params = inputService.readLine3Parameters();

            // Валідація: пари (a2, b2) та (a3, b3) повинні бути неспівпадаючими
            inputService.validateLine2And3Pairs(line2Params[0], line2Params[1], line3Params[0], line3Params[1]);

            // Трансформація рівнянь у загальний вигляд Ax + By + C = 0
            Line L1 = EquationTransformer.canonicalToGeneral(
                    line1Params[0], line1Params[1], line1Params[2], line1Params[3], "L1"
            );
            Line L2 = EquationTransformer.segmentsToGeneral(line2Params[0], line2Params[1], "L2");
            Line L3 = EquationTransformer.segmentsToGeneral(line3Params[0], line3Params[1], "L3");

            // Вивід рівнянь
            ResultFormatter.printEquations(L1, L2, L3);

            // Обробка трьох прямих та аналіз їх взаємного розташування
            ThreeLinesProcessor.ProcessResult result = ThreeLinesProcessor.processThreeLines(L1, L2, L3);

            // Вивід результату
            ResultFormatter.printResult(result);

        } catch (IllegalArgumentException e) {
            System.err.println("\nПомилка вхідних даних: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("\nНепередбачена помилка виконання: " + e.getMessage());
            System.err.println("Дія з виправлення: Перевірте введені дані та логіку програми.");
        }
    }
}
