public class BorderElements {
    public static void main(String[] args) {

        int[][] matrix = {
            {1, 2, 3, 4},
            {5, 6, 7, 8},
            {9, 10, 11, 12},
            {13, 14, 15, 16}
        };

        int rows = matrix.length;
        int cols = matrix[0].length;

        System.out.println("Border elements:");

        for(int i = 0; i < rows; i++) {
            for(int j = 0; j < cols; j++) {

                if(i == 0 || j == 0 || i == rows-1 || j == cols-1) {
                    System.out.print(matrix[i][j] + " ");
                }

            }
        }
    }
}