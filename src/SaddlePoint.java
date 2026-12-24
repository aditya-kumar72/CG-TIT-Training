import java.util.Scanner;
public class SaddlePoint {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[][] grid = new int[3][3];

        System.out.println("Enter 3x3 Grid:");

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                grid[i][j] = sc.nextInt();
            }
        }

        boolean found = false;

        for (int i = 0; i < 3; i++) {

            int min = grid[i][0];
            int col = 0;

            for (int j = 1; j < 3; j++) {
                if (grid[i][j] < min) {
                    min = grid[i][j];
                    col = j;
                }
            }

            boolean isMax = true;

            for (int k = 0; k < 3; k++) {
                if (grid[k][col] > min) {
                    isMax = false;
                    break;
                }
            }

            if (isMax) {
                System.out.println("Saddle Point: " + min +
                        " at (Row " + (i + 1) +
                        ", Col " + (col + 1) + ")");
                found = true;
            }
        }

        if (!found) {
            System.out.println("No Saddle Point Found");
        }


    }
}