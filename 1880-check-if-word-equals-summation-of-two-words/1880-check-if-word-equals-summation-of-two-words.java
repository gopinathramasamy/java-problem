class Solution {
    public boolean isSumEqual(String firstWord, String secondWord, String targetWord) {
        int ans=0;
        String a="";
        String b="";
        String c="";
        for(char ch:firstWord.toCharArray()){
            a+=ch-'a';
        }
        for(char ch:secondWord.toCharArray()){
            b+=ch-'a';
        }
        for(char ch:targetWord.toCharArray()){
            c+=ch-'a';
        }
        int ans1=Integer.parseInt(a);
        int ans2=Integer.parseInt(b);
        int ans3=Integer.parseInt(c);
        ans=ans1+ans2;
        if(ans==ans3){
            return true;
        }
        return false;  
    }
}