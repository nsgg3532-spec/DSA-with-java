package OOps.Abstraction;

public class ShapeArea {
    public static void main(String[] args) {
        
        Shape myCircle = new Circle(10.0);
        Shape myRect = new Rectangle(5.0, 4.0);

        myCircle.calculateArea();
        myRect.calculateArea();
        

        myCircle.showMessage(); 
    }
}
abstract class Shape {
    abstract void calculateArea(); // Abstract method
    
    void showMessage() { // Concrete method
        System.out.println("Area calculation process started...");
    }
}

class Circle extends Shape {
    double radius;
    Circle(double r) { this.radius = r; }

    @Override // Ye batata hai ki hum parent ka method override kar rahe hain
    public void calculateArea() {
        double area = 3.14 * radius * radius;
        System.out.println("Circle Area: " + area);
    }
}

class Rectangle extends Shape {
    double length, width;
    Rectangle(double l, double w) { 
    	this.length = l; 
    	this.width = w; }

    @Override
    public void calculateArea() {
        System.out.println("Rectangle Area: " + (length * width));
    }
}