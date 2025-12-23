package Arrays.Arrays2D;
import java.util.Scanner;
class A2D3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int r = sc.nextInt();
        int c = sc.nextInt();
        int[][] mat = new int[r][c];
        int sum = 0;
        for (int i = 0; i < r; i++)
            for (int j = 0; j < c; j++) {
                mat[i][j] = sc.nextInt();
                sum += mat[i][j];
            }
        double avg = (double) sum / (r * c);
        System.out.println("Average = " + avg);
    }
}
