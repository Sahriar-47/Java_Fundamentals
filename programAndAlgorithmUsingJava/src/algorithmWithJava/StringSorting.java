package algorithmWithJava;

public class StringSorting {
    public static void main(String[] args) {
        String s = "sahriar ahmed";
        char [] charArray = s.toCharArray();
        for(int i=0; i<charArray.length; i++){
            for(int j=i; j<charArray.length-i-1; j++){
                if(charArray[i] > charArray[j]){
                    char temp = charArray[i];
                    charArray[i] = charArray[j];
                    charArray[j] = temp;
                }
            }
        }
        String ans = new String(charArray);
        System.out.println(ans);
    }
}