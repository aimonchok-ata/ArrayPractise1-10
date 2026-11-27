public class Task8 {
    public static void main(String[] args) {

        int[] temp = {16, 18, 20, 19, 21, 22, 17};

        int sum = 0;
        for (int i = 0; i < temp.length; i++) {
            sum = sum + temp[i];
        }
        double average = (double) sum / temp.length;

        int above = 0;
        for (int i = 0; i < temp.length; i++) {
            if (temp[i] > average) {
                above++;
            }
        }
        System.out.println("Average temperature: " + average + "; above: " + above);
    }
}
