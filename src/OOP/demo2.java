package OOP;

public class demo2 {
    public static void main(String[] args) {
        Rectangle rectangle = new Rectangle(4, 40);
        System.out.println("length = " + rectangle.getLength());
        System.out.println("width = " + rectangle.getWidth());

        System.out.println("Area = " + rectangle.getArea());

        System.out.println("Perimeter = " + rectangle.getPerimeter());

    }
}

class Rectangle {
    private double length;
    private double width;

    public double getLength() {
        return length;
    }

    public void setLength(double length) {
        this.length = length;
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    public void setLength(int length) {
        this.length = length;
    }

    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    public Rectangle() {
    }

    public double getArea() {
        return length * width;
    }

    public double getPerimeter() {
        return 2 * (length + width);
    }
}