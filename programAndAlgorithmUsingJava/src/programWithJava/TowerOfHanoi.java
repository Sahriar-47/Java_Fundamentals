package programWithJava;

public class TowerOfHanoi {
        public static void hanoi(int n, String from, String via, String to){
            if(n==1){
                System.out.println("move disk "+n+" from "+from+" to "+to);
            }
            else{
                hanoi(n-1, from, to, via);
                System.out.println("move disk "+n+" from "+from+" to "+to);
                hanoi(n-1, via, from, to);
            }
        }
        public static void main(String args[]){
            int n = 3;
            String from = "A";
            String to = "C";
            String via = "B";
            hanoi(n, from, via, to);
        }
    }

