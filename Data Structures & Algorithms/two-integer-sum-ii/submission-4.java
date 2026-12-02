class Solution {
    public int[] twoSum(int[] numbers, int target) {

        int [] result = new int[2];
        Map<Integer, Integer> map = new HashMap<>();
        for (int i=0;i<numbers.length;i++) {
            map.put(numbers[i], i);
        }

        for (int i=0;i<numbers.length;i++) {
            int complement = target - numbers[i];
            if (map.containsKey(complement)) {
                int j = map.get(complement);
                result[0] = i + 1;
                result[1] = j + 1;
                return result;
            }

        }
        return new int[]{-1, -1};
    }

        /*int [] result = new int[2];
        Map<Integer, Integer> map = new HashMap<>();
        for (int i=0;i<numbers.length;i++) {
            map.put(numbers[i], map.getOrDefault(numbers[i],0)+1);
        } 

         for (int i=0;i<numbers.length;i++) {
            if(target-numbers[i] == map.getKey())

         } */

        /*for(int i=0;i<numbers.length;i++) {
            for(int j=i+1;j<numbers.length-1;j++) {
                if(numbers[i] + numbers[j] == target) {
                    result[0] = i+1;
                    result[1] = j+1;
                }
            }
            
        } */
        /* Arrays.sort(nums);
            int left = 0;
            int right = nums.length - 1;

            while(left < right){
                if(nums[left] + nums[right] > target){
                    right = right - 1;
                }
                else if(nums[left] + nums[right] < target) {
                    left = left + 1;
                }

                else {
                    return new int[]{left+1, right+1};
                }
            }
            return null;
        }*/
        //return result;
}
