public class Task9 {
    public static void main(String[] args) {
        int[][] matrix = {
                {28, 10, 18},
                {27, 17, 27}
        };

        System.out.print("{ ");
        for (int i = 0; i < 2; i++) {
            System.out.print("{ ");
            for (int j = 0; j < 3; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.print("}");
            if (i < 1) {
                System.out.print(", ");
            }
        }
        System.out.print(" }");
    }
}