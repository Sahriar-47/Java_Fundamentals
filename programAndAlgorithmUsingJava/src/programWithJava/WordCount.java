package programWithJava;

import java.util.Scanner;
public class WordCount {
    String str;
    //using setter:
//    public WordCount(String str){
//        this.str = str;
//    }
    //using constructor:
    public WordCount(String str){
        this.str = str;
    }
    public int countWord(){
        if(str == null || str.isEmpty()){
            return 0;
        }
//        split based on space:
        String[] words = str.trim().split("\\s+");
        return words.length;
//        split based on commas:
//        String[] words = str.trim().split("\\s*,\\s*");
//        split based on fullstops:
//        String[] words = str.trim().split("\\s*\\.\\s*");
//        split based on question marks:
        //String[] words = str.trim().split("\\s*\\?\\s*");
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        WordCount obj = new WordCount(s);
        //obj.setstr(s);
        int ans = obj.countWord();
        System.out.println("Number of words: "+ans);
    }
}
