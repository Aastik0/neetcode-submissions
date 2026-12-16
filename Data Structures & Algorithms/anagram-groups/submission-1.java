class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String> > groupA = new HashMap<>();
        for(int i = 0; i<strs.length; i++){
            String s = strs[i];
            int[] count = new int[26];

            for(int j = 0; j< s.length(); j++){
                char c = s.charAt(j);
                count[c - 'a']++;
            }

            String key = Arrays.toString(count);
            groupA.putIfAbsent(key, new ArrayList<>());
            groupA.get(key).add(s);
        }
        return new ArrayList<>(groupA.values());
    }
}
