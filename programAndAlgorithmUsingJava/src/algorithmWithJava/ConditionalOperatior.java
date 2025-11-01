package algorithmWithJava;
import java.util.Scanner;
public class ConditionalOperatior {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int d = sc.nextInt();
        int largest = (a>b)?(a>c?(a>d?a:d):(c>d?c:d)):
                (b>c?(b>d?b:d):(c>d?c:d));
    }
}
