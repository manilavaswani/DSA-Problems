
public class RemoveDuplicate {

    public static int CountUnique(int[] arr) {
        int i = 0;
        for (int j = i + 1; j < arr.length; j++) {
            if (arr[i] != arr[j]) {
                i++;
                arr[i] = arr[j];

           }
        }
        return i+1;
    }
    public static void main(String[] args) {
        int[] arr = { 1,1,2 };
        System.out.println(CountUnique(arr));
    }
}
