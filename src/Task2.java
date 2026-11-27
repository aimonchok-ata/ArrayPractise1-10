import java.util.Arrays;

public class Task2 {
    public static void main(String[] args) {
        int[] a = {1, -3, 5, 8, -4, 5, 1, -1, -5, 7};
        System.out.println(Arrays.toString(a));

        int sum = 0;
        for (int i = 0; i < a.length; i++) {
            if (a[i] > 0) {
                sum = sum + a[i];
            }
        }
        System.out.println("Sum: " + sum);
    }
}
