package algorithmWithJava;
import java.util.*;
public class MagicSquareOdd {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[][] arr = new int[n][n];

        int row = 0, col = n/2;
        for(int value=1; value <=(n*n); value++){
            arr[row][col] = value;

            int newrow = (row-1 + n)%n;
            int newcol = (col+1)%n;

            if(arr[newrow][newcol] == 0){
                row = newrow;
                col = newcol;
            }
            else{
                row = (row+1)%n;
            }
        }

        for(int i=0; i<n; i++){
            for(int j=0; j<n; j++){
                System.out.print(arr[i][j]+"\t");
            }
            System.out.println();
        }
    }
}
