package Sprit2.övning1a;

public class Square implements Figure {

    private int width;
    private int height;
    private int side;

    public Square(int width, int height) {
        if(width!=height) {
            throw new IllegalArgumentException("Alla sidor i en square måste vara lika!");
        }
        this.width = width;
        this.height = height;
    }

    public Square(int side){
        this.width = side;
        this.height = side;
    }

    @Override
    public double getArea() {
        return width * height;
    }
    @Override
    public double getCircumference() {
        return 2*(width + height);
    }

    @Override
    public String toString() {
        return "Square{" + "width=" + width + ", height=" + height + '}';
    }
}
