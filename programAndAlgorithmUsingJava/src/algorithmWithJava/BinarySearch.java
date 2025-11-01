// By Badrul Alom sir's Rule
package algorithmWithJava;
import java.util.*;
public class BinarySearch {
    public static int binarySearch(int[] array, int target) {
        int l = 0;
        int r = array.length - 1;

        while (l < r) {
            int mid = (l + r) / 2;
//            if (array[mid] == target) {
//                return mid;
//            }
            if (array[mid] < target) {
                l = mid + 1;
            }
            else {
                r = mid;
            }
        }
        return r;
    }

    public static void main(String[] args) {
        int[] array = {8,7,2,9,12,18,15};
        Arrays.sort(array);
        int target = 2;

        int idx = binarySearch(array, target);
        if (array[idx]==target) {
            System.out.println("Element found at index: " + idx + " value: " +array[idx]);
        } else {
            System.out.println("Element not found in the array.");
        }
    }
}