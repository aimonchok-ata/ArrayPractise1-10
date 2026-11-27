import java.util.Arrays;

public class Task5 {
    public static void main(String[] args) {

        int[] a = {1, 4, -2, 0, 8, 3};
        System.out.println("Before adding: ");
        System.out.println(Arrays.toString(a));

        for (int i = 0; i < a.length; i++) {
            a[i] = a[i] + 5;
        }
        System.out.println("After adding: ");


        for (int i = 0; i < a.length; i++) {
            System.out.println("["+ a[i] + "]" + ",");

        }
        System.out.println();
    }
}