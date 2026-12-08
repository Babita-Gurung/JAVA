package EasyProblems;

public class ValidPalindrome {
    public static boolean validPalindrome(String s) {
        boolean palindrome = false;
        s.replace(" ","");
        int left =0;
        int right = s.length()-1;

        while(left < right){

            while(left < right && !Character.isLetterOrDigit(s.charAt(left))){
                left+=1;
            }
            while(right < left && !Character.isLetterOrDigit(s.charAt(right))){
                right-=1;
            }
            if(s.charAt(left) != s.charAt(right)) return false;

            left+=1;
            right-=1;

        }

        return true;

    }
}
