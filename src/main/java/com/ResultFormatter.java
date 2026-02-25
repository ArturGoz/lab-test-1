package com;

import java.util.List;

/**
 * Форматер для виведення результатів аналізу взаємного розташування прямих
 */
public class ResultFormatter {

    /**
     * Виводить рівняння прямих у загальному вигляді
     */
    public static void printEquations(Line L1, Line L2, Line L3) {
        System.out.println("\n--- Рівняння прямих у загальному вигляді Ax + By + C = 0 ---");
        System.out.printf("L1: %.2fx + %.2fy + %.2f = 0\n", L1.A, L1.B, L1.C);
        System.out.printf("L2: %.2fx + %.2fy + %.2f = 0\n", L2.A, L2.B, L2.C);
        System.out.printf("L3: %.2fx + %.2fy + %.2f = 0\n", L3.A, L3.B, L3.C);
    }

    /**
     * Виводить результат: всі прямі співпадають
     */
    public static void printCoincident() {
        System.out.println("\nПрямі співпадають");
    }

    /**
     * Виводить результат: прямі не перетинаються
     */
    public static void printNoIntersection() {
        System.out.println("\nПрямі не перетинаються");
    }

    /**
     * Виводить результат: одна точка перетину
     */
    public static void printSingleIntersection(Point point) {
        System.out.printf("\nЄдина точка перетину прямих (x0, y0), x0=%.4f, y0=%.4f\n", point.x, point.y);
    }

    /**
     * Виводить результат: дві точки перетину
     */
    public static void printTwoIntersections(List<Point> points) {
        if (points.size() >= 2) {
            System.out.printf("\nДві точки перетину прямих (x1, y1)=%s, (x2, y2)=%s\n",
                    points.get(0).toString(), points.get(1).toString());
        }
    }

    /**
     * Виводить результат: три точки перетину
     */
    public static void printThreeIntersections(List<Point> points) {
        if (points.size() >= 3) {
            System.out.printf("\nТри точки перетину прямих (X1, Y1)=%s, (X2, Y2)=%s, (X3, Y3)=%s\n",
                    points.get(0).toString(), points.get(1).toString(), points.get(2).toString());
        }
    }

    /**
     * Виводить результат у залежності від типу випадку
     */
    public static void printResult(ThreeLinesProcessor.ProcessResult result) {
        switch (result.processingCase) {
            case ALL_COINCIDENT:
                printCoincident();
                break;
            case NO_INTERSECTION:
                printNoIntersection();
                break;
            case SINGLE_INTERSECTION:
                if (!result.uniquePoints.isEmpty()) {
                    printSingleIntersection(result.uniquePoints.get(0));
                }
                break;
            case TWO_INTERSECTIONS:
                printTwoIntersections(result.uniquePoints);
                break;
            case THREE_INTERSECTIONS:
                printThreeIntersections(result.uniquePoints);
                break;
        }
    }
}
