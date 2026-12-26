package TwoPointer;

public class StringReverse {

    public static String reverseString(String s) {
        char[] c = s.toCharArray();
        int i = 0;
        int j = c.length - 1;

        while (i < j) {
            char temp = c[i];
            c[i] = c[j];
            c[j] = temp;
            i++;
            j--;
        }

        return new String(c);

    }
    public static void main(String[] args) {
        String s = "manila";
        System.out.println(reverseString(s));
    }
    

    //time complexity is O(n) and spce complexity is O(1)
}
