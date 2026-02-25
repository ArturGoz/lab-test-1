package com;

public class Line {
    double A;
    double B;
    double C;
    String name;

    public Line(double A, double B, double C, String name) {
        this.A = A;
        this.B = B;
        this.C = C;
        this.name = name;
    }

    // Метод для проверки на ноль с учетом погрешности
    public static boolean isZero(double val) {
        return Math.abs(val) < ParameterInputService.EPSILON;
    }

    public boolean isParallelOrCoincident(Line other) {
        double determinant = this.A * other.B - other.A * this.B;
        return isZero(determinant);
    }

    // перевіряє, чи є дві лінії співпадаючими, якщо вони паралельні, то перевіряємо, чи вони співпадають
    public boolean isCoincident(Line other) {
        if (!isParallelOrCoincident(other)) {
            return false;
        }
        boolean c1Check = isZero(this.A * other.C - other.A * this.C);
        boolean c2Check = isZero(this.B * other.C - other.B * this.C);
        return c1Check && c2Check;
    }

    public Point getIntersection(Line other) {
        double det = this.A * other.B - other.A * this.B;
        if (isZero(det)) {
            return null;
        }
        double x = -(this.C * other.B - other.C * this.B) / det;
        double y = -(this.A * other.C - other.A * this.C) / det;
        return new Point(x, y);
    }
}
