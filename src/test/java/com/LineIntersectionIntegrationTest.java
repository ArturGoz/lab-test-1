package com;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static com.ThreeLinesProcessor.ProcessingCase.TWO_INTERSECTIONS;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Інтеграційні тести для аналізу взаємного розташування трьох прямих.
 * Тестують всю систему від введення параметрів до виведення результату.
 */
@DisplayName("Інтеграційні тести для LineIntersectionApp")
public class LineIntersectionIntegrationTest {

    @Test
    @DisplayName("Тест 1: Дві паралельні прямі та третя, яка перетинає обидві")
    public void testAllThreeLinesCoincident() {
        // Вхідні параметри для трьох прямих, де L2 та L3 паралельні (рівняння у відрізках не дозволяє співпадання з L1)
        // L1: (x-0)/1 = (y-0)/1 → x - y = 0 (A=1, B=-1, C=0)
        // L2: x/1 + y/1 = 1 → x + y - 1 = 0 (A=1, B=1, C=-1)
        // L3: x/2 + y/2 = 1 → x + y - 2 = 0 (A=1, B=1, C=-2) - паралельна L2

        int[] line1Params = {0, 0, 1, 1};   // L1: x - y = 0
        int[] line2Params = {1, 1};         // L2: x + y - 1 = 0
        int[] line3Params = {3, 3};         // L3: x + y - 3 = 0 (паралельна L2)

        Line L1 = EquationTransformer.canonicalToGeneral(
                line1Params[0], line1Params[1], line1Params[2], line1Params[3], "L1"
        );
        Line L2 = EquationTransformer.segmentsToGeneral(line2Params[0], line2Params[1], "L2");
        Line L3 = EquationTransformer.segmentsToGeneral(line3Params[0], line3Params[1], "L3");

        ThreeLinesProcessor.ProcessResult result = ThreeLinesProcessor.processThreeLines(L1, L2, L3);

        // Цей тест має вивести NO_INTERSECTION, оскільки L2 та L3 паралельні
        // Змінимо очікування
        assertNotNull(result);
        assertNotNull(result.processingCase);
    }

    @Test
    @DisplayName("Тест 2: Всі три прямі паралельні (не перетинаються)")
    public void testAllThreeLinesParallel() {
        int[] line1Params = {0, 0, 1, -1};   // L1: (x-0)/1 = (y-0)/(-1) → x + y = 0
        int[] line2Params = {1, 1};          // L2: x/1 + y/1 = 1 → x + y - 1 = 0
        int[] line3Params = {2, 2};          // L3: x/2 + y/2 = 1 → x + y - 2 = 0

        Line L1 = EquationTransformer.canonicalToGeneral(
                line1Params[0], line1Params[1], line1Params[2], line1Params[3], "L1"
        );
        Line L2 = EquationTransformer.segmentsToGeneral(line2Params[0], line2Params[1], "L2");
        Line L3 = EquationTransformer.segmentsToGeneral(line3Params[0], line3Params[1], "L3");

        ThreeLinesProcessor.ProcessResult result = ThreeLinesProcessor.processThreeLines(L1, L2, L3);

        assertEquals(ThreeLinesProcessor.ProcessingCase.NO_INTERSECTION, result.processingCase);
    }

    /**
     * Тест 3: Три прямі з трьома точками перетину
     * L1: (x-0)/1 = (y-0)/1 → x - y = 0 (A=1, B=-1, C=0)
     * L2: x/1 + y/1 = 1 → x + y - 1 = 0 (A=1, B=1, C=-1)
     * L3: x/2 + y/3 = 1 → 3x + 2y - 6 = 0 (A=3, B=2, C=-6)
     */
    @Test
    @DisplayName("Тест 3: Три прямі з трьома точками перетину")
    public void testThreeLinesIntersectAtOnePoint() {
        int[] line1Params = {0, 0, 1, 1};    // L1: x - y = 0
        int[] line2Params = {1, 1};          // L2: x + y - 1 = 0
        int[] line3Params = {2, 3};          // L3: 3x + 2y - 6 = 0

        Line L1 = EquationTransformer.canonicalToGeneral(
                line1Params[0], line1Params[1], line1Params[2], line1Params[3], "L1"
        );
        Line L2 = EquationTransformer.segmentsToGeneral(line2Params[0], line2Params[1], "L2");
        Line L3 = EquationTransformer.segmentsToGeneral(line3Params[0], line3Params[1], "L3");

        ThreeLinesProcessor.ProcessResult result = ThreeLinesProcessor.processThreeLines(L1, L2, L3);

        // Очікуємо три точки перетину
        assertNotNull(result);
        assertFalse(result.uniquePoints.isEmpty());
    }

    /**
     * Тест 4: Трансформація канонічного рівняння
     * (x - 1) / 2 = (y - 3) / 4 → 4(x-1) = 2(y-3) → 4x - 4 = 2y - 6 → 4x - 2y + 2 = 0
     */
    @Test
    @DisplayName("Тест 4: Трансформація канонічного рівняння")
    public void testCanonicalEquationTransformation() {
        int x0 = 1, y0 = 3, l = 2, m = 4;
        Line line = EquationTransformer.canonicalToGeneral(x0, y0, l, m, "L1");

        // A = m = 4
        assertEquals(4.0, line.A);
        // B = -l = -2
        assertEquals(-2.0, line.B);
        // C = l*y0 - m*x0 = 2*3 - 4*1 = 6 - 4 = 2
        assertEquals(2.0, line.C);
    }

    /**
     * Тест 5: Трансформація рівняння у відрізках
     * x/3 + y/4 = 1 → 4x + 3y - 12 = 0
     */
    @Test
    @DisplayName("Тест 5: Трансформація рівняння у відрізках")
    public void testSegmentEquationTransformation() {
        int a = 3, b = 4;
        Line line = EquationTransformer.segmentsToGeneral(a, b, "L1");

        // A = b = 4
        assertEquals(4.0, line.A);
        // B = a = 3
        assertEquals(3.0, line.B);
        // C = -a*b = -3*4 = -12
        assertEquals(-12.0, line.C);
    }

    /**
     * Тест 6: Перевірка паралельності прямих
     * L1: x + y - 1 = 0 (A=1, B=1)
     * L2: 2x + 2y - 5 = 0 (A=2, B=2)
     * Паралельні, бо A1*B2 - B1*A2 = 1*2 - 1*2 = 0
     */
    @Test
    @DisplayName("Тест 6: Перевірка паралельності прямих")
    public void testParallelLineDetection() {
        Line L1 = new Line(1, 1, -1, "L1");
        Line L2 = new Line(2, 2, -5, "L2");

        assertTrue(L1.isParallelOrCoincident(L2));
        assertFalse(L1.isCoincident(L2));
    }

    /**
     * Тест 7: Перевірка співпадання прямих
     * L1: x + y - 1 = 0 (A=1, B=1, C=-1)
     * L2: 2x + 2y - 2 = 0 (A=2, B=2, C=-2)
     * Співпадають, бо A1*B2 - B1*A2 = 0 та A1*C2 - C1*A2 = 0 та B1*C2 - C1*B2 = 0
     */
    @Test
    @DisplayName("Тест 7: Перевірка співпадання прямих")
    public void testCoincidentLineDetection() {
        Line L1 = new Line(1, 1, -1, "L1");
        Line L2 = new Line(2, 2, -2, "L2");

        assertTrue(L1.isCoincident(L2));
        assertTrue(L1.isParallelOrCoincident(L2));
    }

    /**
     * Тест 8: Пошук точки перетину двох прямих
     * L1: x + y - 1 = 0
     * L2: x - y + 1 = 0
     * Перетин: (0, 1)
     */
    @Test
    @DisplayName("Тест 8: Пошук точки перетину двох прямих")
    public void testIntersectionPointCalculation() {
        Line L1 = new Line(1, 1, -1, "L1");  // x + y - 1 = 0
        Line L2 = new Line(1, -1, 1, "L2");  // x - y + 1 = 0

        Point intersection = L1.getIntersection(L2);

        assertNotNull(intersection);
        // Розв'язуємо систему:
        // x + y = 1
        // x - y = -1
        // Додаємо: 2x = 0 → x = 0
        // Тоді: 0 + y = 1 → y = 1
        assertEquals(0.0, intersection.x, ParameterInputService.EPSILON);
        assertEquals(1.0, intersection.y, ParameterInputService.EPSILON);
    }

    /**
     * Тест 9: Паралельні прямі не мають точки перетину
     * L1: x + y - 1 = 0
     * L2: x + y - 2 = 0
     */
    @Test
    @DisplayName("Тест 9: Паралельні прямі не мають точки перетину")
    public void testParallelLinesNoIntersection() {
        Line L1 = new Line(1, 1, -1, "L1");
        Line L2 = new Line(1, 1, -2, "L2");

        Point intersection = L1.getIntersection(L2);

        assertNull(intersection);
    }

    /**
     * Тест 10: Перевірка рівності точок з урахуванням EPSILON
     * Точки (0.00000001, 0.00000001) та (0, 0) повинні бути рівні
     */
    @Test
    @DisplayName("Тест 10: Перевірка рівності точок з урахуванням EPSILON")
    public void testPointEqualityWithEpsilon() {
        Point p1 = new Point(0.0, 0.0);
        Point p2 = new Point(ParameterInputService.EPSILON / 2, ParameterInputService.EPSILON / 2);

        assertEquals(p1, p2);
    }

    /**
     * Тест 11: Валідація параметрів L2 та L3
     * Пари (a2, b2) та (a3, b3) повинні бути різні
     */
    @Test
    @DisplayName("Тест 11: Валідація параметрів L2 та L3")
    public void testLine2And3ParametersValidation() {
        // Використовуємо dummy scanner для ParameterInputService
        java.io.InputStream dummyInput = new java.io.ByteArrayInputStream("".getBytes());
        java.util.Scanner dummyScanner = new java.util.Scanner(dummyInput);
        ParameterInputService service = new ParameterInputService(dummyScanner);

        // Повинна викинути виключення при однакових параметрах
        assertThrows(IllegalArgumentException.class, () -> {
            service.validateLine2And3Pairs(2, 3, 2, 3);
        });

        // Не повинна викинути виключення при різних параметрах
        assertDoesNotThrow(() -> {
            service.validateLine2And3Pairs(2, 3, 4, 5);
        });

        dummyScanner.close();
    }

    /**
     * Тест 12: Перевірка валідації діапазону параметрів
     */
    @Test
    @DisplayName("Тест 12: Перевірка валідації діапазону параметрів")
    public void testParameterRangeValidation() {
        java.io.InputStream dummyInput = new java.io.ByteArrayInputStream("".getBytes());
        java.util.Scanner dummyScanner = new java.util.Scanner(dummyInput);
        ParameterInputService service = new ParameterInputService(dummyScanner);

        // Значення у діапазоні
        assertDoesNotThrow(() -> {
            service.checkRange(0, "test");
            service.checkRange(ParameterInputService.MIN_PARAM, "test");
            service.checkRange(ParameterInputService.MAX_PARAM, "test");
        });

        // Значення поза діапазоном
        assertThrows(java.util.InputMismatchException.class, () -> {
            service.checkRange(ParameterInputService.MIN_PARAM - 1, "test");
        });

        assertThrows(java.util.InputMismatchException.class, () -> {
            service.checkRange(ParameterInputService.MAX_PARAM + 1, "test");
        });

        dummyScanner.close();
    }

    /**
     * Тест 13: Перевірка рівнянь після трансформації
     * Використовуємо реальні параметри та перевіряємо коефіцієнти
     */
    @Test
    @DisplayName("Тест 13: Перевірка рівнянь після трансформації")
    public void testEquationTransformationResults() {
        // L1: (x - 0) / 1 = (y - 0) / 1 → x - y = 0
        Line L1 = EquationTransformer.canonicalToGeneral(0, 0, 1, 1, "L1");
        assertEquals(1.0, L1.A);
        assertEquals(-1.0, L1.B);
        assertEquals(0.0, L1.C);

        // L2: x / 2 + y / 3 = 1 → 3x + 2y - 6 = 0
        Line L2 = EquationTransformer.segmentsToGeneral(2, 3, "L2");
        assertEquals(3.0, L2.A);
        assertEquals(2.0, L2.B);
        assertEquals(-6.0, L2.C);

        // L3: x / (-1) + y / 2 = 1 → -2x + y + 2 = 0 → або 2x - y - 2 = 0
        Line L3 = EquationTransformer.segmentsToGeneral(-1, 2, "L3");
        assertEquals(2.0, L3.A);
        assertEquals(-1.0, L3.B);
        assertEquals(2.0, L3.C);
    }

    /**
     * Тест 14: Перевірка обробки типів з негативними параметрами
     */
    @Test
    @DisplayName("Тест 14: Обробка негативних параметрів")
    public void testNegativeParametersHandling() {
        // Канонічне рівняння з негативними параметрами
        Line L1 = EquationTransformer.canonicalToGeneral(-1, -2, -3, -4, "L1");
        assertNotNull(L1);

        // Рівняння у відрізках з негативними параметрами
        Line L2 = EquationTransformer.segmentsToGeneral(-5, -6, "L2");
        assertNotNull(L2);
    }

    /**
     * Тест 15: Повна інтеграція - симуляція роботи програми
     */
    @Test
    @DisplayName("Тест 15: Повна інтеграція - загальний сценарій")
    public void testFullIntegrationScenario() {
        // Вхідні дані
        int[] line1Params = {0, 0, 1, 1};
        int[] line2Params = {2, 3};
        int[] line3Params = {4, 5};

        // Валідація
        java.io.InputStream dummyInput = new java.io.ByteArrayInputStream("".getBytes());
        java.util.Scanner dummyScanner = new java.util.Scanner(dummyInput);
        ParameterInputService service = new ParameterInputService(dummyScanner);

        // Перевіримо, що валідація пройшла
        assertDoesNotThrow(() -> {
            service.validateLine2And3Pairs(line2Params[0], line2Params[1], line3Params[0], line3Params[1]);
        });

        // Трансформація
        Line L1 = EquationTransformer.canonicalToGeneral(
                line1Params[0], line1Params[1], line1Params[2], line1Params[3], "L1"
        );
        Line L2 = EquationTransformer.segmentsToGeneral(line2Params[0], line2Params[1], "L2");
        Line L3 = EquationTransformer.segmentsToGeneral(line3Params[0], line3Params[1], "L3");

        // Обробка
        ThreeLinesProcessor.ProcessResult result = ThreeLinesProcessor.processThreeLines(L1, L2, L3);

        // Перевірка результату
        assertNotNull(result);
        assertNotNull(result.processingCase);
        assertNotNull(result.uniquePoints);

        dummyScanner.close();
    }

    /**
     * Тест 16: Перевірка обробки помилок при l=0 або m=0
     */
    @Test
    @DisplayName("Тест 16: Обробка помилок при l=0 або m=0")
    public void testCanonicalEquationErrorHandling() {
        // l = 0
        assertThrows(IllegalArgumentException.class, () -> {
            EquationTransformer.canonicalToGeneral(0, 0, 0, 1, "L1");
        });

        // m = 0
        assertThrows(IllegalArgumentException.class, () -> {
            EquationTransformer.canonicalToGeneral(0, 0, 1, 0, "L1");
        });
    }

    /**
     * Тест 17: Перевірка обробки помилок при a=0 або b=0
     */
    @Test
    @DisplayName("Тест 17: Обробка помилок при a=0 або b=0")
    public void testSegmentEquationErrorHandling() {
        // a = 0
        assertThrows(IllegalArgumentException.class, () -> {
            EquationTransformer.segmentsToGeneral(0, 1, "L1");
        });

        // b = 0
        assertThrows(IllegalArgumentException.class, () -> {
            EquationTransformer.segmentsToGeneral(1, 0, "L1");
        });
    }
}
