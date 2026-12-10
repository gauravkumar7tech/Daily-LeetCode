class Solution {
    public int[] arrayChange(int[] nums, int[][] ops) {
            // this code correct but give the Time Limit Exceeded
            // int n  = op.length;
            // int m  = nums.length;
            // for(int i = 0; i<n; i++){
            //     for(int j  = 0; j<m; j++){
            //         if(op[i][0] == nums[j]){
            //             nums[j] = op[i][1];
            //         }
            //     }
            // }
            // return nums;
        HashMap <Integer, Integer> map = new HashMap<>();
        for(int i = 0; i< nums.length; i++){
            map.put(nums[i],i);
        }
        for(int[]op: ops){
            int oldvalue = op[0], newvalue = op[1];
            if(map.containsKey(oldvalue)){
                int index = map.get(oldvalue);
                nums[index] = newvalue;
                map.remove(oldvalue);
                map.put(newvalue, index);
            }
        }
        return nums;

    } 
}