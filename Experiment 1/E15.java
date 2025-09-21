import java.util.Scanner;
//Manya Mehta 24csu125
class ReverseThreeDigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a 3-digit number: ");
        int num = sc.nextInt();

        int hundreds = num / 100;
        int tens = (num / 10) % 10;
        int units = num % 10;

        int reversed = units * 100 + tens * 10 + hundreds;
        System.out.println("Reversed number: " + reversed);

        sc.close();
    }
}
