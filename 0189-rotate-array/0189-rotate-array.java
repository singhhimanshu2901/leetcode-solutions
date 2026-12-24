class Solution {
    public void rotate(int[] nums, int k) {
        int n = nums.length;
        int j = k%n;
        int[] arr = new int[n];
        for(int i=0 ; i<n ; i++){
            arr[i] = nums[i];
        }
        for(int i=0 ; i<n ; i++){
            int p = (i+j)%n;
            nums[p] = arr[i];
        }
    }
}