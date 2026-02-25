package com;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Модульні тести для окремих компонентів системи
 */
@DisplayName("Модульні тести компонентів")
public class LineIntersectionUnitTest {

    // ===================== Тести Line.java =====================

    @Test
    @DisplayName("Line: Перевірка метода isZero")
    public void testLineIsZero() {
        assertTrue(Line.isZero(0.0));
        assertTrue(Line.isZero(ParameterInputService.EPSILON / 2));
        assertTrue(Line.isZero(-ParameterInputService.EPSILON / 2));
        assertFalse(Line.isZero(ParameterInputService.EPSILON * 2));
        assertFalse(Line.isZero(0.001));
    }

    @Test
    @DisplayName("Line: Конструктор та поля")
    public void testLineConstructor() {
        Line line = new Line(1.5, 2.5, 3.5, "TestLine");
        assertEquals(1.5, line.A);
        assertEquals(2.5, line.B);
        assertEquals(3.5, line.C);
        assertEquals("TestLine", line.name);
    }

    @Test
    @DisplayName("Line: Паралельні прямі (A1*B2 - A2*B1 = 0)")
    public void testParallelLines() {
        Line L1 = new Line(1, 2, 3, "L1");
        Line L2 = new Line(2, 4, 5, "L2");  // A1*B2 - A2*B1 = 1*4 - 2*2 = 0
        assertTrue(L1.isParallelOrCoincident(L2));
    }

    @Test
    @DisplayName("Line: Непаралельні прямі")
    public void testNonParallelLines() {
        Line L1 = new Line(1, 1, 1, "L1");
        Line L2 = new Line(1, 2, 1, "L2");  // A1*B2 - A2*B1 = 1*2 - 1*1 = 1 ≠ 0
        assertFalse(L1.isParallelOrCoincident(L2));
    }

    @Test
    @DisplayName("Line: Співпадаючі прямі")
    public void testCoincidentLines() {
        Line L1 = new Line(1, 2, 3, "L1");
        Line L2 = new Line(2, 4, 6, "L2");  // Кратна перша пряма
        assertTrue(L1.isCoincident(L2));
    }

    @Test
    @DisplayName("Line: Непаралельні прямі не можуть бути співпадаючими")
    public void testNonCoincidentLines() {
        Line L1 = new Line(1, 1, 1, "L1");
        Line L2 = new Line(2, 2, 3, "L2");
        assertFalse(L1.isCoincident(L2));
    }

    @Test
    @DisplayName("Line: Точка перетину двох прямих")
    public void testLineIntersection() {
        // x + y = 2 та x - y = 0
        // Розв'язок: x = 1, y = 1
        Line L1 = new Line(1, 1, -2, "L1");
        Line L2 = new Line(1, -1, 0, "L2");

        Point intersection = L1.getIntersection(L2);
        assertNotNull(intersection);
        assertEquals(1.0, intersection.x, ParameterInputService.EPSILON);
        assertEquals(1.0, intersection.y, ParameterInputService.EPSILON);
    }

    // ===================== Тести Point.java =====================

    @Test
    @DisplayName("Point: Конструктор та координати")
    public void testPointConstructor() {
        Point p = new Point(1.5, 2.5);
        assertEquals(1.5, p.x);
        assertEquals(2.5, p.y);
    }

    @Test
    @DisplayName("Point: Рівність точок")
    public void testPointEquality() {
        Point p1 = new Point(1.0, 2.0);
        Point p2 = new Point(1.0, 2.0);
        assertEquals(p1, p2);
    }

    @Test
    @DisplayName("Point: Рівність з урахуванням EPSILON")
    public void testPointEqualityWithEpsilon() {
        Point p1 = new Point(1.0, 2.0);
        Point p2 = new Point(1.0 + ParameterInputService.EPSILON / 2, 2.0 + ParameterInputService.EPSILON / 2);
        assertEquals(p1, p2);
    }

    // ===================== Тести EquationTransformer.java =====================

    @Test
    @DisplayName("EquationTransformer: Канонічне рівняння")
    public void testCanonicalTransform() {
        // (x - 2) / 3 = (y - 1) / 2
        // 2(x - 2) = 3(y - 1)
        // 2x - 4 = 3y - 3
        // 2x - 3y - 1 = 0
        Line line = EquationTransformer.canonicalToGeneral(2, 1, 3, 2, "L");
        assertEquals(2.0, line.A);      // m = 2
        assertEquals(-3.0, line.B);     // -l = -3
        assertEquals(-1.0, line.C);     // l*y0 - m*x0 = 3*1 - 2*2 = -1
    }

    @ParameterizedTest
    @CsvSource({
        "0, 0, 1, 1",
        "1, 1, 1, 1",
        "-5, 10, 2, 3"
    })
    @DisplayName("EquationTransformer: Канонічне рівняння (параметризовано)")
    public void testCanonicalTransformParameterized(int x0, int y0, int l, int m) {
        Line line = EquationTransformer.canonicalToGeneral(x0, y0, l, m, "L");
        assertEquals(m, line.A);
        assertEquals(-l, line.B);
        assertEquals((double) l * y0 - (double) m * x0, line.C);
    }

    @Test
    @DisplayName("EquationTransformer: Рівняння у відрізках")
    public void testSegmentTransform() {
        // x / 2 + y / 3 = 1
        // 3x + 2y - 6 = 0
        Line line = EquationTransformer.segmentsToGeneral(2, 3, "L");
        assertEquals(3.0, line.A);      // b = 3
        assertEquals(2.0, line.B);      // a = 2
        assertEquals(-6.0, line.C);     // -a*b = -2*3
    }

    @ParameterizedTest
    @CsvSource({
        "1, 1",
        "2, 3",
        "-5, 10"
    })
    @DisplayName("EquationTransformer: Рівняння у відрізках (параметризовано)")
    public void testSegmentTransformParameterized(int a, int b) {
        Line line = EquationTransformer.segmentsToGeneral(a, b, "L");
        assertEquals(b, line.A);
        assertEquals(a, line.B);
        assertEquals((double) -a * b, line.C);
    }

    @Test
    @DisplayName("EquationTransformer: Помилка при l=0")
    public void testCanonicalErrorWhenLIsZero() {
        assertThrows(IllegalArgumentException.class, () -> {
            EquationTransformer.canonicalToGeneral(0, 0, 0, 1, "L");
        });
    }

    @Test
    @DisplayName("EquationTransformer: Помилка при m=0")
    public void testCanonicalErrorWhenMIsZero() {
        assertThrows(IllegalArgumentException.class, () -> {
            EquationTransformer.canonicalToGeneral(0, 0, 1, 0, "L");
        });
    }

    @Test
    @DisplayName("EquationTransformer: Помилка при a=0")
    public void testSegmentErrorWhenAIsZero() {
        assertThrows(IllegalArgumentException.class, () -> {
            EquationTransformer.segmentsToGeneral(0, 1, "L");
        });
    }

    @Test
    @DisplayName("EquationTransformer: Помилка при b=0")
    public void testSegmentErrorWhenBIsZero() {
        assertThrows(IllegalArgumentException.class, () -> {
            EquationTransformer.segmentsToGeneral(1, 0, "L");
        });
    }

    // ===================== Тести ParameterInputService.java =====================

    @Test
    @DisplayName("ParameterInputService: Константи діапазону")
    public void testParameterRange() {
        assertEquals(-133, ParameterInputService.MIN_PARAM);
        assertEquals(133, ParameterInputService.MAX_PARAM);
        assertEquals(1e-8, ParameterInputService.EPSILON);
    }

    @Test
    @DisplayName("ParameterInputService: Валідація діапазону - допустиме значення")
    public void testValidParameterInRange() {
        java.io.InputStream dummyInput = new java.io.ByteArrayInputStream("".getBytes());
        java.util.Scanner scanner = new java.util.Scanner(dummyInput);
        ParameterInputService service = new ParameterInputService(scanner);

        assertDoesNotThrow(() -> service.checkRange(0, "test"));
        assertDoesNotThrow(() -> service.checkRange(ParameterInputService.MIN_PARAM, "test"));
        assertDoesNotThrow(() -> service.checkRange(ParameterInputService.MAX_PARAM, "test"));

        scanner.close();
    }

    @Test
    @DisplayName("ParameterInputService: Валідація діапазону - занадто мале значення")
    public void testParameterBelowMinRange() {
        java.io.InputStream dummyInput = new java.io.ByteArrayInputStream("".getBytes());
        java.util.Scanner scanner = new java.util.Scanner(dummyInput);
        ParameterInputService service = new ParameterInputService(scanner);

        assertThrows(java.util.InputMismatchException.class, () -> {
            service.checkRange(ParameterInputService.MIN_PARAM - 1, "test");
        });

        scanner.close();
    }

    @Test
    @DisplayName("ParameterInputService: Валідація діапазону - занадто велике значення")
    public void testParameterAboveMaxRange() {
        java.io.InputStream dummyInput = new java.io.ByteArrayInputStream("".getBytes());
        java.util.Scanner scanner = new java.util.Scanner(dummyInput);
        ParameterInputService service = new ParameterInputService(scanner);

        assertThrows(java.util.InputMismatchException.class, () -> {
            service.checkRange(ParameterInputService.MAX_PARAM + 1, "test");
        });

        scanner.close();
    }

    @Test
    @DisplayName("ParameterInputService: Валідація L2 та L3 - однакові пари")
    public void testLine2Line3ParametersEqual() {
        java.io.InputStream dummyInput = new java.io.ByteArrayInputStream("".getBytes());
        java.util.Scanner scanner = new java.util.Scanner(dummyInput);
        ParameterInputService service = new ParameterInputService(scanner);

        assertThrows(IllegalArgumentException.class, () -> {
            service.validateLine2And3Pairs(5, 10, 5, 10);
        });

        scanner.close();
    }

    @Test
    @DisplayName("ParameterInputService: Валідація L2 та L3 - різні пари")
    public void testLine2Line3ParametersDifferent() {
        java.io.InputStream dummyInput = new java.io.ByteArrayInputStream("".getBytes());
        java.util.Scanner scanner = new java.util.Scanner(dummyInput);
        ParameterInputService service = new ParameterInputService(scanner);

        assertDoesNotThrow(() -> {
            service.validateLine2And3Pairs(5, 10, 5, 20);
        });

        scanner.close();
    }

    @Test
    @DisplayName("ParameterInputService: getParameterRange()")
    public void testGetParameterRange() {
        String range = ParameterInputService.getParameterRange();
        assertTrue(range.contains("-133"));
        assertTrue(range.contains("133"));
    }

    // ===================== Тести ThreeLinesProcessor.java =====================

    @Test
    @DisplayName("ThreeLinesProcessor: Результат містить uniqePoints та processingCase")
    public void testProcessResultStructure() {
        Line L1 = new Line(1, 0, 0, "L1");
        Line L2 = new Line(0, 1, 0, "L2");
        Line L3 = new Line(1, 1, -1, "L3");

        ThreeLinesProcessor.ProcessResult result = ThreeLinesProcessor.processThreeLines(L1, L2, L3);

        assertNotNull(result);
        assertNotNull(result.uniquePoints);
        assertNotNull(result.processingCase);
    }

    @Test
    @DisplayName("ThreeLinesProcessor: Всі три прямі співпадають")
    public void testAllThreeLinesCoincident() {
        Line L1 = new Line(1, 1, 0, "L1");
        Line L2 = new Line(2, 2, 0, "L2");
        Line L3 = new Line(3, 3, 0, "L3");

        ThreeLinesProcessor.ProcessResult result = ThreeLinesProcessor.processThreeLines(L1, L2, L3);

        assertEquals(ThreeLinesProcessor.ProcessingCase.ALL_COINCIDENT, result.processingCase);
        assertTrue(result.uniquePoints.isEmpty());
    }

    @Test
    @DisplayName("ThreeLinesProcessor: Обробка трьох непаралельних прямих")
    public void testThreeNonParallelLines() {
        // L1: x = 0 (A=1, B=0, C=0)
        // L2: y = 0 (A=0, B=1, C=0)
        // L3: x + y = 1 (A=1, B=1, C=-1)
        Line L1 = new Line(1, 0, 0, "L1");
        Line L2 = new Line(0, 1, 0, "L2");
        Line L3 = new Line(1, 1, -1, "L3");

        ThreeLinesProcessor.ProcessResult result = ThreeLinesProcessor.processThreeLines(L1, L2, L3);

        assertNotNull(result);
        assertTrue(result.uniquePoints.size() > 0);
    }

    // ===================== Тести ResultFormatter.java =====================

    @Test
    @DisplayName("ResultFormatter: Форматування результатів")
    public void testResultFormatterMethods() {
        // Просто перевіримо, що методи працюють без виключень
        Line L1 = new Line(1, 1, 0, "L1");
        Line L2 = new Line(1, 2, 0, "L2");
        Line L3 = new Line(1, 3, 0, "L3");

        assertDoesNotThrow(() -> {
            ResultFormatter.printEquations(L1, L2, L3);
        });

        assertDoesNotThrow(() -> {
            ResultFormatter.printCoincident();
        });

        assertDoesNotThrow(() -> {
            ResultFormatter.printNoIntersection();
        });

        Point p = new Point(1, 2);
        assertDoesNotThrow(() -> {
            ResultFormatter.printSingleIntersection(p);
        });

        java.util.List<Point> points = new java.util.ArrayList<>();
        points.add(new Point(1, 2));
        points.add(new Point(3, 4));
        assertDoesNotThrow(() -> {
            ResultFormatter.printTwoIntersections(points);
        });

        points.add(new Point(5, 6));
        assertDoesNotThrow(() -> {
            ResultFormatter.printThreeIntersections(points);
        });
    }

    @Test
    @DisplayName("ResultFormatter: printResult() для кожного випадку")
    public void testPrintResultForAllCases() {
        Line L1 = new Line(1, 1, 0, "L1");
        Line L2 = new Line(1, 2, 0, "L2");
        Line L3 = new Line(1, 3, 0, "L3");

        ThreeLinesProcessor.ProcessResult result = ThreeLinesProcessor.processThreeLines(L1, L2, L3);

        assertDoesNotThrow(() -> {
            ResultFormatter.printResult(result);
        });
    }
}
