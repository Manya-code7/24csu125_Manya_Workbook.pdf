import java.util.Scanner;
//MANYA MEHTA 24CSU125
public class ArrayMenu {
    
    /
    public static int sumAll(int[] arr) {
        int sum = 0;
        for (int num : arr) {
            sum += num;
        }
        return sum;
    }

    public static int sumAlternate(int[] arr) {
        int sum = 0;
        for (int i = 0; i < arr.length; i += 2) { 
            sum += arr[i];
        }
        return sum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] arr = new int[5];

        // DoD 1: Asking user to enter elements
        System.out.println("Enter 5 integers:");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        // DoD 2: Menu-driven approach
        int choice;
        do {
            System.out.println("\nMenu:");
            System.out.println("1. Sum of all elements");
            System.out.println("2. Sum of alternate elements");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Sum of all elements = " + sumAll(arr));
                    break;
                case 2:
                    System.out.println("Sum of alternate elements = " + sumAlternate(arr));
                    break;
                case 3:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        } while (choice != 3);

        sc.close();
    }
}

