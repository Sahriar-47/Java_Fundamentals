package exceptionHandling;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class CheckedExample {
    public static void main(String[] args) throws IOException {
        String root = "C:\\Users\\tarek\\Downloads";
        System.out.println("Current root directory: " +root);
        String path = root+ "\\it22034.txt";
        System.out.println("File path: " + path);

        try {
            FileReader f = new FileReader(path);
            BufferedReader b = new BufferedReader(f);
            for(int i = 0; i<=3; i++) {
                System.out.println(b.readLine());
            }
            f.close();
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("I/O Error occur: " +e.getMessage());
        }
    }
}
