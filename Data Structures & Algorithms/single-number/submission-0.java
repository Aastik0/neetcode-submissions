class Solution {
    public int singleNumber(int[] nums) {
HashSet<Integer> dupl = new HashSet<>();
int i = 0;
while(i < nums.length){
    if(dupl.contains(nums[i])){
        dupl.remove(nums[i]);
    }
    else{
        dupl.add(nums[i]);
    }
    i++;
}
return dupl.iterator().next();
    }
}
