package algorithmWithJava;

public class SelectionSort {
    public static void selectionSort(int[] arr){
        int n = arr.length;
        int minIndex;
        for(int i=0; i<n-1; i++){
            minIndex = i;
            for(int j=i+1; j<n; j++){
                if(arr[j] < arr[minIndex])
                    minIndex = j;
            }
            swap(arr, i, minIndex);
        }
    }
    public static void swap(int[] arr, int i, int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
    public static void main(String args[]){
        int[] arr = {2,5,3,6,41,1,9,8};
        selectionSort(arr);

        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
}
