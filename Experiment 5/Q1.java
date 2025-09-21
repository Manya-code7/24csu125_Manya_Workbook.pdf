class Shape {
    public void printShape() {
        System.out.println("This is shape");
    }
}

class Rectangle extends Shape {
    public void printRectangle() {
        System.out.println("This is rectangular shape");
    }
}

class Circle extends Shape {
    public void printCircle() {
        System.out.println("This is circular shape");
    }
}

class Square extends Rectangle {
    public void printSquare() {
        System.out.println("Square is a rectangle");
    }
    
    public void demoCalls() {
        // Call method of Shape class:
        super.printShape();     // or just printShape()
        
        // Call method of Rectangle class:
        this.printRectangle();  // or simply printRectangle()
        
        // You can also call your own class method:
        printSquare();
    }
}

public class TestShapes {
    public static void main(String[] args) {
        Square s = new Square();
        s.demoCalls();
    }
}

