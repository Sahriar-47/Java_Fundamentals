package algorithmWithJava;

public class MaxMim {
    public static int[] maxMin(int[] arr, int left, int right){
        int[] res = new int[2];
        if(left == right){
            res[0] = arr[left];
            res[1] = arr[left];
            return res;
        }
        if(left+1 == right){
            res[0] = Math.max(arr[left],arr[right]);
            res[1] = Math.min(arr[left],arr[right]);
            return res;
        }

        int mid = (left+right)/2;
        int[] leftRes = maxMin(arr, left, mid);
        int[] rightRes = maxMin(arr, mid+1, right);

        res[0] = Math.max(leftRes[0],rightRes[0]);
        res[1] = Math.min(leftRes[1],rightRes[1]);
        return res;
    }
    public static void main(String args[]){
        int[] arr={2,5,6,8,1,9,3};
        int n = arr.length;

        int[] finalRes = maxMin(arr, 0, n-1);
        System.out.println("max element: "+finalRes[0]);
        System.out.println("min element: "+finalRes[1]);


    }
}
