package algorithmWithJava;

public class HeapSort {
    public void heapSort(int[] arr){
        int n = arr.length;
        for(int i=n/2-1; i>=0; i--){
            heapify(arr, n, i);
        }
        for(int i=n-1; i>=0; i--){
            int temp = arr[0];
            arr[0] = arr[i];
            arr[i] = temp;

            heapify(arr, i, 0);
        }
    }
    public void heapify(int[] arr, int n, int i){
        int root = i;
        int left = 2*i + 1;
        int right = 2*i + 2;

        if(left < n && arr[left] > arr[root])
            root = left;
        if(right < n && arr[right] > arr[root])
            root = right;

        if(root != i){
            int swap = arr[i];
            arr[i] = arr[root];
            arr[root] = swap;

            heapify(arr, n, i);
        }
    }
    public void printarray(int[] arr){
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }

    public static void main(String args[]){
        HeapSort obj = new HeapSort();
        int[] arr = {12,11,13,5,6,7};
        System.out.println("original array:");
        obj.printarray(arr);

        obj.heapSort(arr);
        System.out.println("sorted array:");
        obj.printarray(arr);
    }
}
