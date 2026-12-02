class Solution {
    public boolean isAnagram(String s, String t) {

        String sorted_s = sort(s);
        String sorted_t = sort(t);

        return sorted_s.equals(sorted_t);
    }

    private String sort(String str) {
        // Convert the string to a character array
        char[] charArray = str.toCharArray();

        // Sort the character array
        Arrays.sort(charArray);

        // Convert the sorted character array back to a string
        return new String(charArray);
    }
}
