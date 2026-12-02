class Solution {
    public List<Integer> findMissingElements(int[] nums) {
        List<Integer> list=new ArrayList<>();
        HashMap<Integer,Integer> map=new HashMap<>();
        int max=Integer.MIN_VALUE;
        int min=Integer.MAX_VALUE;
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
            if(nums[i]>max){
                max=nums[i];
            }if(nums[i]<min){
                min=nums[i];
            }
        }
        for(int i=min;i<max;i++){
            if(!map.containsKey(i)){
                list.add(i);
            }
        }
        return list;
    }
}