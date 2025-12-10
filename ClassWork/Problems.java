import java.math.BigInteger;
import java.util.Scanner;

public class Problems {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in); // Create Scanner object

        System.out.println("Enter your number: ");
        int num = sc.nextInt(); // Read an integer
        System.out.println("Factorial of " + num + ": " + factorial(num));




        // System.out.println("Enter your name: ");
        // String name = sc.nextLine(); // Read a full line

        // System.out.print("Enter your age: ");
        // int age = sc.nextInt(); // Read an integer

        // System.out.println("Hello, " + name + ". You are " + age + " years old.");

        // sc.close(); // Always close the scanner

        // int[] array05 = { 5, 3, 8, 4, 2 };
        // System.out.println();
        // bubbleSort(array05);
        // System.out.println(Arrays.toString(array05));
        // int num = 5;
        // System.out.println("Factorial of " + num + ": " + factorial(num));
    }

    static BigInteger factorial(int n) {// 5
        BigInteger result = BigInteger.ONE;
        for (int i = 2; i <= n; i++) {
            result = result.multiply(BigInteger.valueOf(i));
        }
        return result;
    }

    static int factorial1(int n) {
        if (n == 0)
            return 1;
        return n * factorial1(n - 1);
    }

    // 3,5, 8, 4, 2
    // 3,5, 8, 4, 2
    // 3,5, 4, 8, 2
    // 3,5, 4, 2, 8
    // 3,5, 4, 2, 8
    // 3,4, 5, 2, 8
    // 3,4, 2, 5, 8
    // 3,4, 2, 5, 8
    // 3,2, 4, 5, 8
    // 2,3, 4, 5, 8
    static void bubbleSort(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - i - 1; j++) {
                if (arr[j] < arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }
}
