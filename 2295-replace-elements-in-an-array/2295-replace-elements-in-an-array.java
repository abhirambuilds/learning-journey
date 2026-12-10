class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer> map=new HashMap<>();
        int res[]=new int[nums.length];
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],i);
            res[i]=nums[i];
        }
        for(int i=0;i<operations.length;i++){
            int oldVal=operations[i][0];
            int newVal=operations[i][1];
            int index=map.get(oldVal);
            map.put(newVal,index);
            map.remove(oldVal);
            res[index]=newVal;
        }
        return res;
    }
}