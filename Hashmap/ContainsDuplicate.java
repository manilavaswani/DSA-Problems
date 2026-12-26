package Hashmap;

import java.util.HashSet;

public class ContainsDuplicate {


    public static boolean containsDuplicate(int arr[]) {
        HashSet<Integer> set = new HashSet<>();
        for (int val : arr) {
            if (set.contains(val))
                return true;
            set.add(val);
        }

        return false;

    }
    public static void main(String[] args) {
        int arr[] = { 1, 2, 3, 5 };
        System.out.println(containsDuplicate(arr));
    }
}
