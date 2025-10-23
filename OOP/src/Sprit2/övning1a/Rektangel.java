package Sprit2.övning1a;

public class Rektangel implements Figure {
    private int height;
    private int width;

    public Rektangel(int height, int width) {
        this.height = height;
        this.width = width;
    }

    public int getHeight() {
        return height;
    }

    public int getWidth() {
        return width;
    }


    @Override
    public double getArea() {
        return height * width;
    }

    @Override
    public double getCircumference() {
        return 2 * (height + width);
    }

    @Override
    public String toString() {
        return "Rektangel{" + "height=" + height + ", width=" + width + '}';
    }
}
