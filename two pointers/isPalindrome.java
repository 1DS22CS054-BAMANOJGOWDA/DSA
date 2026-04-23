class Solution {
    public boolean isPalindrome(String s) {
        int left = 0;
        int right = s.length()-1;

        while(left < right){
            while((left < right) && !Character.isLetterOrDigit(s.charAt(left))){
                left++;
            }
            while(left < right && !Character.isLetterOrDigit(s.charAt(right))){
                right--;
            }
            if(Character.toLowerCase(s.charAt(left)) != Character.toLowerCase(s.charAt(right))){
                return false;
            }
            right--;
            left++;
        }
        return true;
    }
}

/*


time - o(n)
space - o(1)


Pattern Card — Two Pointers (Updated)

Trigger: String/Array + comparing from both ends + skip conditions
Key Java tools:

Character.isLetterOrDigit(c) — check valid char
Character.toLowerCase(c) — case-insensitive compare
Inner while guards with left < right — prevent out of bounds
*/