public class Solution {
    public boolean hasDuplicate(int[] nums) {
        Arrays.sort(nums);
        for(int i=0;i<nums.length-1;i++){
            if(nums[i]==nums[i+1]){
                return true;
            }
        }
        return false;
    }
}
//optimal solution
//Hashset<Integer> hs = new Hashset<>();
//for(int ele : nums){
//if(hs.contains(ele)){
//   hs.add(ele);
//}
//else{
//    return true;
//}
//}
//return false;