import java.util.Scanner;
public class Practice {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t > 0) {
            int num = sc.nextInt();
            if(isEven(num))
                System.out.println("Even");
            else
                System.out.println("Odd");
            t--;
        }
    }

    public static boolean isEven(int num) {
        // Complete this method
        if(num%2 == 0)
            return true;
        else
            return false;
    }
}
