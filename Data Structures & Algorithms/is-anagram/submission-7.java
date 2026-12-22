class Solution {
    public boolean isAnagram(String s, String t) {
        char[] sArray = s.toCharArray();
        char[] tArray = t.toCharArray();
        Arrays.sort(sArray);
        String sSort = new String(sArray);
        
        Arrays.sort(tArray);
        String tSort = new String(tArray);

        if (sSort.equals(tSort)) {
            return true;
        } else {
            return false;
        }
    }
}
