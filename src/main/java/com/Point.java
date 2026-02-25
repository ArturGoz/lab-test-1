package com;

public class Point {
    double x;
    double y;

    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Point point = (Point) o;
        return Line.isZero(x - point.x) && Line.isZero(y - point.y);
    }

    @Override
    public String toString() {
        return String.format("(%.4f; %.4f)", x, y);
    }
}
