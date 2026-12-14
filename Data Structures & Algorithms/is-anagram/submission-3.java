class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()==t.length()) {
            HashMap<Character, Integer> s1 = new HashMap<>();
            HashMap<Character, Integer> t1 = new HashMap<>();
            for(int i=0;i<s.length();i++) {
                char ch = s.charAt(i);
                if(s1.containsKey(ch)) {
                    int count = s1.get(ch);
                    count+=1;
                    s1.put(ch, count);
                }
                else {
                    s1.put(ch, 1);
                }
            }

            for(int i=0;i<t.length();i++) {
                char ch = t.charAt(i);
                if(t1.containsKey(ch)) {
                    int count = t1.get(ch);
                    count+=1;
                    t1.put(ch, count);
                }
                else {
                    t1.put(ch, 1);
                }
            }
            return s1.equals(t1);
        }
        else {
            return false;
        }
    }
}
