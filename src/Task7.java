import java.util.Arrays;

public class Task7 {
    public static void main(String[] args) {

        int[] a = {1, 5, 8, 2, 3, 9, 7, 6};
        System.out.println(Arrays.toString(a));

        int[] evens = new int[a.length];

        int k = 0;
        for (int i = 0; i < a.length; i++) {
            if (a[i] % 2 == 0) {
                evens[k] = a[i];
                k++;
            }
        }
        System.out.println("Evens: ");

        for (int i = 0; i < k; i++) {
            System.out.print(evens[i] + " ");
        }
        System.out.println();
    }
}