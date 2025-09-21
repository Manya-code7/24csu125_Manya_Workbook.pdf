import java.util.Scanner;

class Complex {
    private double real;
    private double imag;
    
    public Complex(double real, double imag) {
        this.real = real;
        this.imag = imag;
    }
    
    // addition
    public Complex add(Complex other) {
        return new Complex(this.real + other.real,
                           this.imag + other.imag);
    }
    
    // subtraction
    public Complex subtract(Complex other) {
        return new Complex(this.real - other.real,
                           this.imag - other.imag);
    }
    
    // multiplication
    public Complex multiply(Complex other) {
        double realPart = this.real * other.real - this.imag * other.imag;
        double imagPart = this.real * other.imag + this.imag * other.real;
        return new Complex(realPart, imagPart);
    }
    
    @Override
    public String toString() {
        return String.format("%.2f + %.2fi", real, imag);
    }
}

public class ComplexCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Enter first complex number:");
        System.out.print("  Real part: ");
        double r1 = scanner.nextDouble();
        System.out.print("  Imaginary part: ");
        double i1 = scanner.nextDouble();
        Complex c1 = new Complex(r1, i1);
        
        System.out.println("Enter second complex number:");
        System.out.print("  Real part: ");
        double r2 = scanner.nextDouble();
        System.out.print("  Imaginary part: ");
        double i2 = scanner.nextDouble();
        Complex c2 = new Complex(r2, i2);
        
        Complex sum = c1.add(c2);
        Complex diff = c1.subtract(c2);
        Complex prod = c1.multiply(c2);
        
        System.out.println("\nResults:");
        System.out.println("Sum        = " + sum);
        System.out.println("Difference = " + diff);
        System.out.println("Product    = " + prod);
        
        scanner.close();
    }
}

