class Solution {
    public long maxProduct(int[] nums) {
        int n = nums.length;
        int m1 = 0;
        int m2 = 0;
        for(int i=0 ; i<n ; i++){
            int m = Math.abs(nums[i]);
            if(m1<m){
                m2 = m1;
                m1 = m;
            }
            else if(m2<m){
                m2 = m;
            }
        }
        long p1 = (long)m1;
        long p2 = (long)m2;
        long prod = p1*p2*100000;
        return prod;

    }
}