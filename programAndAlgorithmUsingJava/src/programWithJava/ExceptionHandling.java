package programWithJava;//control flow of try-catch clause
//when exception occur in try block
//then handled in catch block

public class ExceptionHandling {
    public static void main(String [] args){
        int[] arr = new int[4];

        try{
            int i = arr[4];
            //this statement will never execute
            //as exception is raised by above statement.
            System.out.println("inside try block");
        }
        catch(ArrayIndexOutOfBoundsException ex){
            System.out.println("exception caught in catch block");
        }
        finally{
            System.out.println("finally block executed");
        }
        //rest proagram will be executed.
        System.out.println("outside try-catch block");

    }
}
