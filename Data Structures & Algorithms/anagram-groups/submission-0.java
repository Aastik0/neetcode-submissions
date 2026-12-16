class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap< String, List <String> > groupAnagram = new HashMap<>();

        for(int i = 0; i<strs.length; i++){
            String s = strs[i];
            int [] count = new int[26];

            for(int j=0; j<s.length(); j++){
                char c = s.charAt(j);
                count[c - 'a']++;
            }

            String key = Arrays.toString(count);
            groupAnagram.putIfAbsent(key, new ArrayList<>());
            groupAnagram.get(key).add(s);
        }
        return new ArrayList<>(groupAnagram.values());
    }
}
