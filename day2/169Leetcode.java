class Solution {
    public int majorityElement(int[] nums) {
        int[] maxcnt={0,0};

        Arrays.sort(nums);
        int cnt=0;
        int i=0;
        if(nums.length==1) return nums[0];
       for(i=0;i<nums.length-1;i++){
        if(nums[i]==nums[i+1]){
            cnt++;
            if(nums.length-2==i){
                maxcnt[1]=Math.max(maxcnt[1],cnt);
                if(maxcnt[1]==cnt){
                    maxcnt[0]=nums[i];
                }
            }
        }
        else{ 
            maxcnt[1]=Math.max(maxcnt[1],cnt);
            if(maxcnt[1]==cnt){
                maxcnt[0]=nums[i];
            }
            cnt=0;
        }
       }
       return maxcnt[0];
    }
}