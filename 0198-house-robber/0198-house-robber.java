class Solution {
    public int rob(int[] nums) {
        int rob = 0;    
        int notRob = 0; 

        for (int n : nums) {
            int newRob = notRob + n;  
            notRob = Math.max(notRob, rob); 
            rob = newRob;
        }

        return Math.max(rob, notRob);
    }
}
