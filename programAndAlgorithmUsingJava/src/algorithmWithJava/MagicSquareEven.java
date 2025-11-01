package algorithmWithJava;
import java.util.*;
public class MagicSquareEven {
    public static void main(String args[]) {
        int[][] arr = new int[4][4];
        Scanner sc = new Scanner(System.in);
        int k=1;
        for(int i=0; i<4; i++){
            for(int j=0; j<4; j++){
                if(i != j && (i+j) != 3)
                    arr[i][j] = k;
                k++;
            }
        }
        k = 1;
        for(int i=3; i>=0; i--){
            for(int j=3; j>=0; j--){
                if(i == j || (i+j) == 3)
                    arr[i][j] = k;
                k++;
            }
        }
        for(int i=0; i<4; i++){
            for(int j=0; j<4; j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
    }
}
