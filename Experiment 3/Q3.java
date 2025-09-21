import java.util.Scanner;
//ManyaMehta 24csu125
public class CountEvenOdd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of array: ");
        int size = sc.nextInt();
        int[] arr = new int[size];
        System.out.println("Enter " + size + " elements:");
        for (int i = 0; i < size; i++) {
            arr[i] = sc.nextInt();
        }
        int evenCount = 0, oddCount = 0;
        for (int num : arr) {
            if (num % 2 == 0) {
                evenCount++;
            } else {
                oddCount++;
            }
        }
        int[] evenArray = new int[evenCount];
        int[] oddArray = new int[oddCount];
        int eIndex = 0, oIndex = 0;
        for (int num : arr) {
            if (num % 2 == 0) {
                evenArray[eIndex++] = num;
            } else {
                oddArray[oIndex++] = num;
            }
        }System.out.println("\nArray length: " + size);
        System.out.print("Even numbers (" + evenCount + "): ");
        for (int num : evenArray) {
            System.out.print(num + " ");
        }
         System.out.print("\nOdd numbers (" + oddCount + "): ");
        for (int num : oddArray) {
            System.out.print(num + " ");
        }}}
