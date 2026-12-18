import java.util.*;

class Solution {
    public int[] exclusiveTime(int n, List<String> logs) {
        int[] res = new int[n];
        Deque<Integer> stack = new ArrayDeque<>();
        int prevTime = 0;
        
        for (String log : logs) {
            String[] parts = log.split(":");
            int fnId = Integer.parseInt(parts[0]);
            String action = parts[1];
            int ts = Integer.parseInt(parts[2]);
            
            if (action.equals("start")) {
                if (!stack.isEmpty()) {
                    res[stack.peek()] += ts - prevTime;
                }
                stack.push(fnId);
                prevTime = ts;
            } else {
                res[stack.pop()] += ts - prevTime + 1;
                prevTime = ts + 1;
            }
        }
        
        return res;
    }
}