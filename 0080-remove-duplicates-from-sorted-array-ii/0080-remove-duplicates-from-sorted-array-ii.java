class Solution {
    public int removeDuplicates(int[] nums) {
        HashMap<Integer , Integer> map = new HashMap<>();
        for(int x : nums){
            if(map.containsKey(x))
                map.put(x,map.get(x)+1);
            else
                map.put(x,1);
        }
        List<Integer> l = new ArrayList<>();
        for(int key : map.keySet()){
            int a = map.get(key);
            if(a>=2){
                l.add(key);
                l.add(key);
            }
            else
                l.add(key);
        }
        Collections.sort(l);
        for(int i=0 ; i<l.size() ; i++){
            nums[i] = l.get(i);
        }
        return l.size();
    }
}