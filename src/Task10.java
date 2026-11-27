public class Task10 {
    public static void main(String[] args) {

        int[][] matrix = {
                {0, 1, 8},
                {2, 0, 4},
                {0, 7, 0}
        };
        System.out.print("{ ");
        for (int i = 0; i < 3; i++) {
            System.out.print("{ ");
            for (int j = 0; j < 3; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.print("}");
            if (i < 2) {
                System.out.print(",");
            }
        }
        System.out.print(" }");

        int zeros = 0;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (matrix[i][j] == 0) {
                    zeros++;
                }
            }
        }
        System.out.println(" ");
        System.out.println("Zeros: " + zeros);
    }
}
