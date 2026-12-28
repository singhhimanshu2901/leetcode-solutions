class Solution {
    public boolean vowel(char s){
        return s == 'a' || s == 'e' || s=='i' || s=='o' || s == 'u';
    }
    public int maxVowels(String s, int k) {
        int n = s.length();
        int max = 0;
        int count = 0;
        int i=0 , j=0;
        while(j<n){
            if(vowel(s.charAt(j)))
                count+=1;
            if(j-i+1 == k){
                max = Math.max(count,max);
                if(vowel(s.charAt(i)))
                    count--;
                i++;
            }
            j+=1;
        }
        return max;
    }
}