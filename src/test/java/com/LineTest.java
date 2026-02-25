package com;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class LineTest {

    @Test
    @DisplayName("Тест 1 - Каноніч->Загальне: типовий випадок (x0=1, y0=2, l=3, m=4)")
    void testCanonicalToGeneral_typical() {
        Line l = EquationTransformer.canonicalToGeneral(1, 2, 3, 4, "L");
        assertEquals(4, l.A);
        assertEquals(-3, l.B);
        assertEquals(2, l.C);
    }

    @Test
    @DisplayName("Тест 2 - Відрізки->Загальне: типовий випадок (a=2, b=3)")
    void testSegmentsToGeneral_typical() {
        Line l = EquationTransformer.segmentsToGeneral(2, 3, "L");
        assertEquals(3, l.A);
        assertEquals(2, l.B);
        assertEquals(-6, l.C);
    }

    @Test
    @DisplayName("Тест 3 - Паралелізм/Співпадання: паралельні, не співпадають (l1(2,3,4), l2(4,6,7))")
    void testParallelLines() {
        Line l1 = new Line(2, 3, 4, "L1");
        Line l2 = new Line(4, 6, 7, "L2");
        assertTrue(l1.isParallelOrCoincident(l2));
        assertFalse(l1.isCoincident(l2));
    }

    @Test
    @DisplayName("Тест 4 - Совпадання: повне совпадання прямих (l1(2,3,4), l2(4,6,8))")
    void testCoincidentLines() {
        Line l1 = new Line(2, 3, 4, "L1");
        Line l2 = new Line(4, 6, 8, "L2");
        assertTrue(l1.isCoincident(l2));
    }

    @Test
    @DisplayName("Тест 5 - Перетин: знаходження точки перетину двох прямих (x-y=0 та y=2)")
    void testIntersection() {
        Line l1 = new Line(1, -1, 0, "L1"); // x-y=0
        Line l2 = new Line(0, 1, -2, "L2"); // y=2
        Point p = l1.getIntersection(l2);
        assertNotNull(p);
        assertEquals(2, p.x, 1e-8);
        assertEquals(2, p.y, 1e-8);
    }

    @Test
    @DisplayName("Тест 6 - Без перетину: паралельні прямі без точки перетину (x-y=0 та 2x-2y+3=0)")
    void testNoIntersection_parallel() {
        Line l1 = new Line(1, -1, 0, "L1");
        Line l2 = new Line(2, -2, 3, "L2");
        assertNull(l1.getIntersection(l2));
    }

    @Test
    @DisplayName("Деякоректні дані - Тест 1: Каноніч->Загальне, мінімальні граничні значення")
    void testCanonicalToGeneral_min() {
        Line l = EquationTransformer.canonicalToGeneral(-133, -133, 1, 1, "L");
        assertEquals(1, l.A);
        assertEquals(-1, l.B);
        assertEquals(1*(-133) - 1*(-133), l.C);
    }

    @Test
    @DisplayName("Деякоректні дані - Тест 2: Відрізки->Загальне, максимальні граничні значення")
    void testSegmentsToGeneral_max() {
        Line l = EquationTransformer.segmentsToGeneral(133, 133, "L");
        assertEquals(133, l.A);
        assertEquals(133, l.B);
        assertEquals(-133*133, l.C);
    }

    @Test
    @DisplayName("Деякоректні дані - Тест 3a: Каноніч->Загальне, некоректний параметр (l=0)")
    void testCanonicalToGeneral_invalidL() {
        Exception e = assertThrows(IllegalArgumentException.class, () ->
            EquationTransformer.canonicalToGeneral(1, 2, 0, 3, "L")
        );
        assertTrue(e.getMessage().contains("l та m не можуть дорівнювати нулю"));
    }

    @Test
    @DisplayName("Деякоректні дані - Тест 3б: Каноніч->Загальне, некоректний параметр (m=0)")
    void testCanonicalToGeneral_invalidM() {
        Exception e = assertThrows(IllegalArgumentException.class, () ->
            EquationTransformer.canonicalToGeneral(1, 2, 3, 0, "L")
        );
        assertTrue(e.getMessage().contains("l та m не можуть дорівнювати нулю"));
    }

    @Test
    @DisplayName("Деякоректні дані - Тест 4a: Відрізки->Загальне, некоректний параметр (a=0)")
    void testSegmentsToGeneral_invalidA() {
        Exception e = assertThrows(IllegalArgumentException.class, () ->
            EquationTransformer.segmentsToGeneral(0, 2, "L")
        );
        assertTrue(e.getMessage().contains("a та b не можуть дорівнювати нулю"));
    }

    @Test
    @DisplayName("Деякоректні дані - Тест 4б: Відрізки->Загальне, некоректний параметр (b=0)")
    void testSegmentsToGeneral_invalidB() {
        Exception e = assertThrows(IllegalArgumentException.class, () ->
            EquationTransformer.segmentsToGeneral(2, 0, "L")
        );
        assertTrue(e.getMessage().contains("a та b не можуть дорівнювати нулю"));
    }
}
