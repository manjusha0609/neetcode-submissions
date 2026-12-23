class Solution {
    public String reverseWords(String s) {
        int lastSpaceIndex=-1;
        char[] chArray=s.toCharArray();
        int len=s.length();
        for(int strIndex=0; strIndex<=len;strIndex++){ //string index keeps incrementing every iteration
            if(strIndex==len||chArray[strIndex]==' '){//string Index at space => we encountered a ' ' or we reached the end(for last word)
                //update startIndx to word start
                int startIndex = lastSpaceIndex + 1;
                int endIndex= strIndex-1;
                //we got our word indices
                while(startIndex<endIndex){
                    char temp=chArray[startIndex];
                    chArray[startIndex] = chArray[endIndex];
                    chArray[endIndex] = temp;
                    startIndex++;
                    endIndex--;
                }
                lastSpaceIndex=strIndex;

            }
        }
        return new String(chArray);
    }
}
