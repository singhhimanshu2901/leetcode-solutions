class Solution {
    public int searchInsert(int[] nums, int target) {
        int n=nums.length;
        int k=0,i=0;
        while(n!=0){
            if(nums[i]==target)
                return i;
            if(nums[i]<target)
                k++;
            i++;
            n--;    
        }
        return k;
    }
}