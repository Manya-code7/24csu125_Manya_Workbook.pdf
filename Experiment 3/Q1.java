    import java.util.Scanner;

    public class ArrayMinMax {
        public static void main(String[] args) {
            Scanner scan = new Scanner(System.in);

            System.out.print("Enter length of array: ");
            int n = scan.nextInt();

            int arr[] = new int[n];

            System.out.println("Enter " + n + " elements:");
            for (int i = 0; i < n; i++) {
                arr[i] = scan.nextInt();
            }

            // Initialize min and max
            int min = arr[0];
            int max = arr[0];

            // Loop to find min and max
            for (int i = 1; i < n; i++) {
                if (arr[i] < min) {
                    min = arr[i];
                }
                if (arr[i] > max) {
                    max = arr[i];
                }
            }

            System.out.println("Minimum element = " + min);
            System.out.println("Maximum element = " + max);

            scan.close();
        }
    }
