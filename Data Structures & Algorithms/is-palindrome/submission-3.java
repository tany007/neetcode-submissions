class Solution {
    public boolean isPalindrome(String s) {
        
        char[] charArray = s.toCharArray();
        int i = 0;
        for(char c : charArray) {
            if(Character.isLetterOrDigit(c)) {
                charArray[i++] = Character.toLowerCase(c);
            }
        }
        int left = 0;
        int right = i - 1;
        int mid = left + (right - left)/2;

        while(left < right) {
            if(charArray[left] != charArray[right]){
                return false;
            } else {
                left++;
                right--;
            }
        }
        return true;
    }
}
