import java.util.Arrays;

public abstract class TwoSum {

    public static int[] TwoSum(int[] arr, int target) {
        int i = 0;
        int j = arr.length - 1;

        while (i < j) {
            if (arr[i] + arr[j] != target)
                j--;

            else
                return new int[] { i, j };

        }
        
        return new int[] {-1,-1};

    }

    public static void main(String[] args) {
        int arr[] = { 2, 7, 11, 15 };
        int target = 9;
        System.out.println(Arrays.toString(TwoSum(arr, target)));
    }
    
}
