package Sprit2.övning1a;

import java.util.ArrayList;
import java.util.List;

public class HuvudProgram {

    HuvudProgram() {
        List<Figure> figures = new ArrayList<>();

        figures.add(new Circle(50));
        figures.add(new Circle(25));
        figures.add(new Rektangel(10,20));
        figures.add(new Rektangel(5,10));

        for (Figure f : figures) {
            //System.out.println("Figur: "+f.getClass().getSimpleName());
            System.out.println(f.toString());
            System.out.println("Area: "+f.getArea());
            System.out.println("Circumference: "+f.getCircumference());

        }
    }

    public static void main(String[] args) {

        HuvudProgram huvudProgram = new HuvudProgram();


    }
}
