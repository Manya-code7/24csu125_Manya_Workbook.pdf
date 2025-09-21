import java.util.Scanner;
//MANYAMEHTA24CSU125
class Area {
    private double length;
    private double breadth;
    public Area(double length, double breadth) {
        this.length = length;
        this.breadth = breadth;}
    public double returnArea() {
        return length * breadth; }}
public class RectangleAreaDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter length of rectangle: ");
        double len = scanner.nextDouble();
        System.out.print("Enter breadth of rectangle: ");
        double br = scanner.nextDouble();
        Area rect = new Area(len, br);
        double area = rect.returnArea();
       System.out.println("The area of the rectangle is: " + area);
        
        scanner.close();
    }
}
