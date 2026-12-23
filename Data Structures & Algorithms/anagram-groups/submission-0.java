class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String,List<String>> hm=new HashMap<>();
        List<List<String>> result= new ArrayList<>();
        for(int i=0;i<strs.length;i++){
            char[] sorted= strs[i].toCharArray();
            Arrays.sort(sorted);
            String sortedString=new String(sorted);
            List<String> group= new ArrayList<>();
            if(!hm.containsKey(sortedString)){
                group.add(strs[i]);
                hm.put(sortedString,group);
            }
            else{
                group=hm.get(sortedString);
                group.add(strs[i]);
                hm.put(sortedString,group);
            }
        }
        for(String a: hm.keySet()){
            result.add(hm.get(a));
        }
        return result;
        
    }
}
