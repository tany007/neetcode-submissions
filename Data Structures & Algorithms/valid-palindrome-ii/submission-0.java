class Solution {
    public boolean validPalindrome(String s) {
        
        char[] charArray = s.toCharArray();
        int i = 0;
        for(char c : charArray) {
            if(Character.isLetterOrDigit(c)){
                charArray[i++] = Character.toLowerCase(c);
            }
        }
        int left = 0;
        int right = i - 1;

        while(left < right) {
            if(charArray[left] != charArray[right]) {
                int tempLeft = left + 1;
                int tempRight = right;
                boolean skipLeftValid = true;
                while(tempLeft < tempRight) {
                    if(charArray[tempLeft] != charArray[tempRight]){
                        skipLeftValid = false;
                        break;
                    }
               tempLeft++;
               tempRight--;
                }
            if(skipLeftValid){
                return true;
            }

            tempLeft = left;
            tempRight = right - 1;
            boolean skipRightValid = true;
            while(tempLeft < tempRight){
                if(charArray[tempLeft] != charArray[tempRight]){
                    skipRightValid = false;
                    break;
                }
                tempLeft++;
                tempRight--;
            }
            return skipRightValid;
        }
        left++;
        right--;
    }
    return true;
    }
}