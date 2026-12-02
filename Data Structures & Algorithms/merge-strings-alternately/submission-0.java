class Solution {
    public String mergeAlternately(String word1, String word2) {

        char []w1 = word1.toCharArray();
        char []w2 = word2.toCharArray();

        int leftw1 = 0;
        int leftw2 = 0;

        char [] result = new char[w1.length + w2.length];
        int resultIndex = 0;

        while(leftw1 < w1.length && leftw2 < w2.length) {
            result[resultIndex++] = w1[leftw1++];
            result[resultIndex++] = w2[leftw2++];
        }

        while(leftw1 < w1.length){
            result[resultIndex++] = w1[leftw1++];
        }

        while(leftw2 < w2.length){
            result[resultIndex++] = w2[leftw2++];
        }

        return new String(result);
        
    }
}