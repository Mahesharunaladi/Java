class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
       HashMap<Integer,Integer>has=new HashMap<>();
       for(int i=0;i<nums.length;i++){
        has.put(nums[i],i);
       } 
       for(var oper:operations)
       {
        nums[has.get(oper[0])]=oper[1];
        has.put(oper[1],has.get(oper[0]));
       }
       return nums;
    }
}