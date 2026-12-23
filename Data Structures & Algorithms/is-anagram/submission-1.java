class Solution {
    public boolean isAnagram(String s, String t) {
        Hashtable<Character,Integer> ht=new Hashtable<>();
        Hashtable<Character,Integer> ht1=new Hashtable<>();
        for(int i=0;i<s.length();i++)
        {
            // if(ht.containsKey(s.charAt(i))){
            //     ht.put(s.charAt(i),ht.get(s.charAt(i))+1);
            // }
            // ht.put(s.charAt(i),1);
            ht.put(s.charAt(i),ht.getOrDefault(s.charAt(i),0)+1);
        }
        for(int i=0;i<t.length();i++)
        {
        //     if(ht1.containsKey(t.charAt(i))){
        //         ht1.put(t.charAt(i),ht1.get(t.charAt(i))+1);
        //     }
        //     ht1.put(t.charAt(i),1);
            ht1.put(t.charAt(i),ht1.getOrDefault(t.charAt(i),0)+1);
        }
        if(ht.equals(ht1)) return true;
        return false;

    }
}
