// Single file: TestShape.java

abstract class Shape {
    int dim1, dim2;

    public Shape() {}

    public Shape(int dim1, int dim2) {
        this.dim1 = dim1;
        this.dim2 = dim2;
    }

    public abstract void printArea();
}

class Circle extends Shape {
    int r;

    public Circle(int r) {
        this.r = r;
    }

    @Override
    public void printArea() {
        System.out.println("Area of Circle: " + 3.14 * r * r);
    }
}

class Rectangle extends Shape {
    public Rectangle(int dim1, int dim2) {
        super(dim1, dim2);
    }

    @Override
    public void printArea() {
        System.out.println("Area of Rectangle: " + dim1 * dim2);
    }
}

class Triangle extends Shape {
    public Triangle(int dim1, int dim2) {
        super(dim1, dim2);
    }

    @Override
    public void printArea() {
        System.out.println("Area of Triangle: " + 0.5 * dim1 * dim2);
    }
}

public class TestShape {
    public static void main(String[] args) {
        Shape shape;

        shape = new Circle(5);
        shape.printArea();

        shape = new Triangle(10, 10);
        shape.printArea();

        shape = new Rectangle(10, 10);
        shape.printArea();
    }
}