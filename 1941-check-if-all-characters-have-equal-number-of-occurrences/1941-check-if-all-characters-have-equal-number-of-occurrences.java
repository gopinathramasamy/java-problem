class Solution {
    public boolean areOccurrencesEqual(String s) {
        int freq[]=new int[26];
        for(char ch:s.toCharArray()){
            int num=ch-'a';
            freq[num]++;
        }
        int check = 0;
        for(int i=0;i<freq.length;i++){
            if(freq[i]>0 && check==0){
                check = freq[i];
            }
            if(check>0 && freq[i]>0 && check!=freq[i]){
                return false;
            }
        }
        return true;
    }
}