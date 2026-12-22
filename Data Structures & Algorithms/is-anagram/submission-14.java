class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }

        HashMap<Character, Integer> countS = new HashMap<>();
        HashMap<Character, Integer> countT = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {
            int val = 0;
            if (countS.get(s.charAt(i)) != null) {
                val = countS.get(s.charAt(i));
            } 
            int val2 = 0;
            countS.put(s.charAt(i), 1 + val);
            if (countT.get(t.charAt(i)) != null) {
                val2 = countT.get(t.charAt(i));
            } 
            countT.put(t.charAt(i), 1 + val2);
        }
        for (Map.Entry<Character, Integer> entry : countS.entrySet()){
            Character key = entry.getKey();
            if (!countS.equals(countT)) {
                return false;
            }
        }  
        return true;
    }
}
