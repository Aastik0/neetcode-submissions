class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> map  = new HashMap<>();
        for(int i = 0; i<nums.length;i++){
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }
        List<Integer>[] bucket = new List[nums.length + 1];

        for(int i = 0; i<bucket.length; i++){
            bucket[i] = new ArrayList<>();
        }

        ArrayList<Integer> keys =  new ArrayList<>(map.keySet());

        for(int i = 0; i<keys.size(); i++){
            int number = keys.get(i);
            int frequency = map.get(number);

             bucket[frequency].add(number);
        }
        int result[] = new int[k];
        int index = 0;

        for(int i = bucket.length-1 ; i>=0; i--){
            for(int j = 0; j<bucket[i].size(); j++){

                result[index] = bucket[i].get(j);
                index++;
        if(index == k){
            return result;
        }
        }

        }
return result;
    }
}



           