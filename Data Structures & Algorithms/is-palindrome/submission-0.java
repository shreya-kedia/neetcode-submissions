class Solution {
    public boolean isPalindrome(String s) {
        // int front = 0;
        // int back = s.length();

        for(int front = 0, back= s.length()-1; front < back; front++, back--){
           while(front<back && !Character.isLetterOrDigit(s.charAt(front))) front++;
           while(front<back && !Character.isLetterOrDigit(s.charAt(back))) back--;
           
            if(Character.toLowerCase(s.charAt(front)) !=
               Character.toLowerCase(s.charAt(back))) {
                return false;
            }
        }

        return true;
    }
}
