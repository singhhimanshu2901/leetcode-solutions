class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int n = bulbs.size();
        List<Integer> list = new ArrayList<>();
        for(int i=0 ; i<n ; i++){
            int k = bulbs.get(i);
            if(list.contains(k)){
                list.remove(Integer.valueOf(k));
            }
            else{
                list.add(k);
            }
        }
        Collections.sort(list);
        return list;
    }
}