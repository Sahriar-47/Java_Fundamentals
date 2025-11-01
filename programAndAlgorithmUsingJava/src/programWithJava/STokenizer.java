package programWithJava;

import java.util.StringTokenizer;

public class STokenizer {
    public static void main(String[] args){
        String str = "java is fun.";
        StringTokenizer obj = new StringTokenizer(str," ");
        while(obj.hasMoreTokens()){
            System.out.println(obj.nextToken());
       }
    }
}
