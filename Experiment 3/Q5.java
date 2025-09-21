import java.util.Scanner;
//MANYA MEHTA 24CSU125
public class ArrayOperations {

    
    public static void displayReverse(int[] arr) {
        System.out.println("Array in reverse order:");
        for (int i = arr.length - 1; i >= 0; i--) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }


    public static void removeDuplicates(int[] arr) {
        int[] unique = new int[arr.length];
        int size = 0;

        for (int i = 0; i < arr.length; i++) {
            boolean isDuplicate = false;
            for (int j = 0; j < size; j++) {
                if (arr[i] == unique[j]) {
                    isDuplicate = true;
                    break;
                }
            }
            if (!isDuplicate) {
                unique[size++] = arr[i];
            }
        }

        System.out.println("Array after removing duplicates:");
        for (int i = 0; i < size; i++) {
            System.out.print(unique[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
