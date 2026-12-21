class Solution {
    public void moveZeroes(int[] arr) {

        int n = arr.length;
        int right = 0;
        for(int i=0;i<n;i++) {
            if(arr[i]!=0){
                int temp = arr[i];
                arr[i] = arr[right];
                arr[right] = temp;
                right++;
            }
        }
    }
}