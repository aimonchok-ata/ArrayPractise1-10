import java.util.Arrays;

public class Task4 {
    public static void main(String[] args) {

        int[] a = {14, 9, 11, 10, 13, 8, 18};
        System.out.println(Arrays.toString(a));

        int min = a[0];
        int index = 0;
        for (int i = 1; i < a.length; i++) {
            if (a[i] < min) {
                min = a[i];
                index = i;
            }
        }
        System.out.println("Min: " + min + ", index: " + index);
    }
}
