import java.util.*;

class Solution {
    public List<String> buildArray(int[] target, int n) {
        List<String> ops = new ArrayList<>();
        int current = 1;
        
        for (int num : target) {
            while (current < num) {
                ops.add("Push");
                ops.add("Pop");
                current++;
            }
            ops.add("Push");
            current++;
        }
        
        return ops;
    }
}