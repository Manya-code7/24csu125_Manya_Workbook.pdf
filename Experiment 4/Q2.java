//MANYAMEHTA24CSU125
public class Triangle {
    double a, b, c;
    public Triangle() {
        this.a = 3.0;
        this.b = 4.0;
        this.c = 5.0;}
    public double perimeter() {
        return a + b + c;}
    public double area() {
        double s = perimeter() / 2.0;
        return Math.sqrt(s * (s - a) * (s - b) * (s - c));}
     public void display() {
        System.out.println("Triangle sides: " + a + ", " + b + ", " + c);
        System.out.println("Perimeter = " + perimeter());
        System.out.println("Area = " + area()); }
    public static void main(String[] args) {
        Triangle t = new Triangle();
        t.display();
    }
}
