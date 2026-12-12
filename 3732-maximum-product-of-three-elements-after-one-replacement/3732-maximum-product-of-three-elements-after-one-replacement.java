class Solution {
    public long maxProduct(int[] nums) {
        int n = nums.length;
        long m1 = 0;
        long m2 = 0;
        for(int i=0 ; i<n ; i++){
            long m = Math.abs(nums[i]);
            if(m1<m){
                m2 = m1;
                m1 = m;
            }
            else if(m2<m){
                m2 = m;
            }
        }
        return m1*m2*100000;

    }
}