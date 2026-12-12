class Solution {
    public long maxProduct(int[] nums) {
        int n = nums.length;
        int[] arr = new int[n];
        for(int i=0 ; i<n ; i++){
            if(nums[i]<0){
                arr[i] = nums[i]*(-1);
            }
            else
                arr[i] = nums[i];
        }
        Arrays.sort(arr);
        long p1 = (long)arr[n-1];
        long p2 = (long)arr[n-2];
        long prod = p1*p2*100000;
        return prod;

    }
}