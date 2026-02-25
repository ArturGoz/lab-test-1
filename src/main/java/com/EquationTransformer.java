package com;

/**
 * Утиліт для трансформації рівнянь прямих з різних форм у загальний вигляд Ax + By + C = 0
 */
public class EquationTransformer {

    /**
     * Трансформація канонічного рівняння (3): (x - x0)/l = (y - y0)/m
     * у загальний вигляд Ax + By + C = 0
     *
     * Перетворення:
     * (x - x0)/l = (y - y0)/m
     * m(x - x0) = l(y - y0)
     * mx - mx0 = ly - ly0
     * mx - ly - mx0 + ly0 = 0
     * mx - ly + (ly0 - mx0) = 0
     * Отже: A = m, B = -l, C = ly0 - mx0
     */
    public static Line canonicalToGeneral(int x0, int y0, int l, int m, String name) throws IllegalArgumentException {
        if (l == 0 || m == 0) {
            throw new IllegalArgumentException("Некоректні вхідні дані для прямої типу 3: параметри l та m не можуть дорівнювати нулю.");
        }
        double B = -l;
        double C = (double) l * y0 - (double) m * x0;
        return new Line(m, B, C, name);
    }

    /**
     * Трансформація рівняння у відрізках (4): x/a + y/b = 1
     * у загальний вигляд Ax + By + C = 0
     *
     * Перетворення:
     * x/a + y/b = 1
     * bx + ay = ab
     * bx + ay - ab = 0
     * Отже: A = b, B = a, C = -ab
     */
    public static Line segmentsToGeneral(int a, int b, String name) throws IllegalArgumentException {
        if (a == 0 || b == 0) {
            throw new IllegalArgumentException("Некоректні вхідні дані для прямої типу 4: параметри a та b не можуть дорівнювати нулю.");
        }
        double C = (double) -a * b;
        return new Line(b, a, C, name);
    }
}
