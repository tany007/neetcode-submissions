class Solution {
    public int lengthOfLongestSubstring(String s) {
        int maxLength = 0;
        if (s == null || s.isEmpty()) {
            return 0;
        }

        for(int i=0;i<s.length();i++) {
            Set<Character> set = new HashSet<>();
            for(int j=i;j<s.length();j++){
                char c = s.charAt(j);
                if(set.contains(c)){
                    break;
                }
                set.add(c);
                int currentLength = j - i + 1;
                maxLength = Math.max(maxLength, currentLength);
            }
        }
        return maxLength;
        
        
    }
}
