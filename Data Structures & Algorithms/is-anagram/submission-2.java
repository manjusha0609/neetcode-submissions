class Solution {
    public boolean isAnagram(String s, String t) {
        int[] charArray= new int[26];
        if(s.length()!=t.length()) return false;
        for(char c: s.toCharArray()){
            charArray[c-'a']++;
        }
        for(char c: t.toCharArray()){
            charArray[c-'a']--;
        }
        for(int i: charArray){
            if(i!=0) return false;
        }
        return true;
    }
}
