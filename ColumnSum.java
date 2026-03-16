import java.util.Scanner;

public class ColumnSum {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int rows = 3, cols = 3;
        int[][] matrix = new int[rows][cols];

        System.out.println("Enter matrix elements:");

        for(int i = 0; i < rows; i++){
            for(int j = 0; j < cols; j++){
                matrix[i][j] = sc.nextInt();
            }
        }

        for(int j = 0; j < cols; j++){
            int sum = 0;

            for(int i = 0; i < rows; i++){
                sum += matrix[i][j];
            }

            System.out.println("Sum of column " + (j+1) + " = " + sum);
        }
    }
}