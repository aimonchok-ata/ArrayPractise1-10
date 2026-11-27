import java.util.Arrays;

public class Task6 {
    public static void main(String[] args) {

        int[] a = {8, 9, 5, 12, 60, 18, 42, 7};
        System.out.println(Arrays.toString(a));

        int count = 0;
        for (int i = 1; i < a.length; i++) {
            if (a[i] > a[0]) {
                count++;
            }
        }
        System.out.println("Count: " + count);
    }
}
