package com;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PointTest {

    @Test
    @DisplayName("Тест 1 - Рівність: однакові точки (1.0, 2.0) та (1.0, 2.0)")
    void testEquals_samePoint() {
        Point p1 = new Point(1.0, 2.0);
        Point p2 = new Point(1.0, 2.0);
        assertEquals(p1, p2);
    }

    @Test
    @DisplayName("Тест 2 - Рівність: точки з різницею менше EPSILON повинні бути рівними")
    void testEquals_differentPoint() {
        Point p1 = new Point(1.0, 2.0);
        Point p2 = new Point(1.0, 2.0 + ParameterInputService.EPSILON / 2); // різниця менше EPSILON
        assertEquals(p1, p2);
    }

    @Test
    @DisplayName("Тест 3 - Рівність: точки з різницею більше EPSILON не повинні бути рівними")
    void testEquals_notEqual() {
        Point p1 = new Point(1.0, 2.0);
        Point p2 = new Point(1.0, 2.0 + ParameterInputService.EPSILON * 2); // різниця більше EPSILON
        assertNotEquals(p1, p2);
    }

    @Test
    @DisplayName("Тест 4 - Форматування: координати точки (1.2346; 2.3457) до 4 знаків")
    void testToString_format() {
        Point p = new Point(1.234567, 2.345678);
        String expected = "(1,2346; 2,3457)";
        assertEquals(expected, p.toString());
    }
}
