import java.util.Scanner;

public class Task3 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int[] a = new int[8];


        for (int i = 0; i < a.length; i++) {
            System.out.print("Enter number " + (i + 1) + ": ");
            while (!sc.hasNextInt()) {
                System.out.print("This is not an integer. Try again: ");
                sc.next();
            }
            a[i] = sc.nextInt();
        }


        System.out.print("Array: ");
        for (int i = 0; i < a.length; i++) {
            System.out.print(a[i] + " ");
        }
        System.out.println();


        int count = 0;
        for (int i = 0; i < a.length; i++) {
            if (a[i] >= 10 && a[i] <= 20) {
                count++;
            }
        }
        System.out.println("Count (from 10 to 20): " + count);

        sc.close();
    }
}

