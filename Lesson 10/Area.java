class Shape {
    public double getArea() {
        return 0;
    }
}
class Triangles extends Shape{
    private double base;
    private double height;
    public Triangles(double base, double height) {
        this.base = base;
        this.height = height;
    }

public double getArea(){
    return 0.5 * base * height;
    }
}
class Square extends Shape {
    private double side;
    public Square(double side) {
        this.side = side;
    }
    public double getArea() {
        return side*side;
    }
}
class Area {
    public static void main(String[] args) {
        Shape[] shape = new Shape[2];
        shape[0] = new Square(5);

shape[1] = new Triangles(2, 2);

System.out.println("Area of the Square: shape" + shape[0].getArea());
System.out.println("Area of the Triangle" + shape[1].getArea());
    }
}


