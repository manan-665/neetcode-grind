class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> map = new HashMap<>();
        for (int i = 0; i < strs.length; i++) {
            int[] freq = new int[26];
            String str = strs[i];
            for (int j = 0; j < str.length(); j++) {
                char ch = str.charAt(j); 
                int val = ch - 'a';
                freq[val] += 1;
            }
            String fs = Arrays.toString(freq); 
            if (map.containsKey(fs)) {
                map.get(fs).add(str);
            } else {
                map.put(fs, new ArrayList<>(Arrays.asList(str)));
            }
        }
        return new ArrayList<>(map.values());
    }
}
