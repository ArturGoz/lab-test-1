package com;

import java.util.ArrayList;
import java.util.List;

/**
 * Сервіс обробки трьох прямих для аналізу їх взаємного розташування
 */
public class ThreeLinesProcessor {

    /**
     * Результат обробки трьох прямих
     */
    public static class ProcessResult {
        public List<Point> uniquePoints;
        public ProcessingCase processingCase;

        public ProcessResult(List<Point> uniquePoints, ProcessingCase processingCase) {
            this.uniquePoints = uniquePoints;
            this.processingCase = processingCase;
        }

    }

    /**
     * Можливі випадки розташування трьох прямих
     */
    public enum ProcessingCase {
        ALL_COINCIDENT,           // Всі три прямі співпадають
        NO_INTERSECTION,          // Прямі не перетинаються (паралельні або частково паралельні)
        SINGLE_INTERSECTION,      // Одна точка перетину (дві або три прямі на одній, третя перпендикулярна)
        TWO_INTERSECTIONS,        // Дві точки перетину
        THREE_INTERSECTIONS       // Три точки перетину (загальний випадок)
    }

    /**
     * Обробляє три прямі та аналізує їх взаємне розташування
     */
    public static ProcessResult processThreeLines(Line L1, Line L2, Line L3) {
        // Перевірка: всі три прямі співпадають
        if (L1.isCoincident(L2) && L2.isCoincident(L3)) {
            return new ProcessResult(new ArrayList<>(), ProcessingCase.ALL_COINCIDENT);
        }

        // Визначення паралельності (без співпадання)
        boolean L1_L2_parallel = L1.isParallelOrCoincident(L2) && !L1.isCoincident(L2);
        boolean L1_L3_parallel = L1.isParallelOrCoincident(L3) && !L1.isCoincident(L3);
        boolean L2_L3_parallel = L2.isParallelOrCoincident(L3) && !L2.isCoincident(L3);

        // Перевірка: прямі не перетинаються
        // Чотири випадки: діві з трьох паралельні між собою, одна збігається з однією з них
        if ((L1.isCoincident(L2) && L2_L3_parallel) ||
                (L1.isCoincident(L3) && L2_L3_parallel) ||
                (L2.isCoincident(L3) && L1_L2_parallel) ||
                (L1_L2_parallel && L1_L3_parallel)) {
            return new ProcessResult(new ArrayList<>(), ProcessingCase.NO_INTERSECTION);
        }

        // Пошук перетинів: знаходимо унікальні точки перетину трьох пар прямих
        List<Point> uniquePoints = findUniqueIntersections(L1, L2, L3);

        // Визначення типу результату на основі кількості унікальних точок
        ProcessingCase caseType;
        if (uniquePoints.size() == 1) {
            caseType = ProcessingCase.SINGLE_INTERSECTION;
        } else if (uniquePoints.size() == 2) {
            caseType = ProcessingCase.TWO_INTERSECTIONS;
        } else if (uniquePoints.size() == 3) {
            caseType = ProcessingCase.THREE_INTERSECTIONS;
        } else {
            // Якщо немає точок перетину і не в особливих випадках, то прямі паралельні
            caseType = ProcessingCase.NO_INTERSECTION;
        }

        return new ProcessResult(uniquePoints, caseType);
    }

    /**
     * Знаходить унікальні точки перетину трьох пар прямих
     */
    private static List<Point> findUniqueIntersections(Line L1, Line L2, Line L3) {
        List<Point> intersectionPoints = new ArrayList<>();

        // Перетин L1 та L2
        Point P12 = L1.getIntersection(L2);
        if (P12 != null) {
            intersectionPoints.add(P12);
        }

        // Перетин L1 та L3
        Point P13 = L1.getIntersection(L3);
        if (P13 != null && !isDuplicate(P13, intersectionPoints)) {
            intersectionPoints.add(P13);
        }

        // Перетин L2 та L3
        Point P23 = L2.getIntersection(L3);
        if (P23 != null && !isDuplicate(P23, intersectionPoints)) {
            intersectionPoints.add(P23);
        }

        return intersectionPoints;
    }

    /**
     * Перевіряє, чи точка вже присутня в списку (з урахуванням погрішності EPSILON)
     */
    private static boolean isDuplicate(Point point, List<Point> points) {
        for (Point p : points) {
            if (point.equals(p)) {
                return true;
            }
        }
        return false;
    }
}
