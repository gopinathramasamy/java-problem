class Solution {
    public int[] numberOfPairs(int[] nums) {
        int count=0;
        int div=0;
        int arr[]=new int[101];
        for(int i=0;i<nums.length;i++){
            arr[nums[i]]++;
        }
        for(int i=0;i<101;i++){
            if(arr[i]>0){
                count+=arr[i]/2;   
                div+=arr[i]%2;
            }      
        }
        return new int[]{count,div};
    }
}