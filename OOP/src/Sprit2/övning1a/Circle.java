package Sprit2.övning1a;

import java.awt.*;

public class Circle implements Figure {
    private int radius;

    Circle(int radius) {
        this.radius = radius;
    }

    public int getRadius() {
        return radius;
    }


    @Override
    public double getArea() {
        double area = radius * radius * Math.PI;
        return area;
    }

    @Override
    public double getCircumference() {
        double circumference = 2 * Math.PI * radius;
        return circumference;
    }

    @Override
    public String toString() {
        return "Cirkel{" + "radius=" + radius + '}';
    }
}
