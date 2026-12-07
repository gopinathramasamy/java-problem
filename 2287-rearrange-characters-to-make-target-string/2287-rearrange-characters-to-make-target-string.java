class Solution {
    public int rearrangeCharacters(String s, String target) {
        int arr1[]=new int[26];
        int arr2[]=new int[26];
        for(char ch:s.toCharArray()){
            arr1[ch-'a']++;
        }
        for(char ch:target.toCharArray()){
            arr2[ch-'a']++;
        }
        int ans=Integer.MAX_VALUE;
        for(int i=0;i<26;i++){
            if(arr2[i]>0){
               ans=Math.min(ans,arr1[i]/arr2[i]);
            }
        }
        return ans;
    }
}