package TwoPointer;

public class validPalindrome {

    public static boolean isPalindrome(String s) {
        // char c[] = s.toCharArray();
        int i = 0;
        int j = s.length() - 1;
        if(s.charAt(i) != s.charAt(j))
            return false;

        while (i < j) {
            if (s.charAt(i) != s.charAt(j))
                return false;
            i++;
            j--;
        }
        
        return true;
    }
    public static void main(String[] args) {
        String s = "abcba";
        System.out.println(isPalindrome(s));
    }
}
