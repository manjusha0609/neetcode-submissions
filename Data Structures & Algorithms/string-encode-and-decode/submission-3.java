class Solution {

    public String encode(List<String> strs) {
        StringBuilder res= new StringBuilder();
        //"length#string"
        for(String s: strs){
            res.append(s.length()).append('#').append(s);
        }
        return res.toString();

    }

    public List<String> decode(String str) {
        List<String> res=new ArrayList<>();
        int i=0;
        while(i < str.length()){
            int j=i;
            while(str.charAt(j)!='#'){
                j++;
            } //navigate to # because that is where length of the string ends and the actual struing starts after #
            int length = Integer.parseInt(str.substring(i,j)); //length of string // i is included, j is not included
            i=j+1; //update i to the next character of # => that would be j
            j=i+length; //now i + length would give the position of the end character of the string
            res.add(str.substring(i,j)); //i is included, j is not included/
            i=j; //update i to be the end character of the current string => next character would be length
        }
        return res;

    }
}
