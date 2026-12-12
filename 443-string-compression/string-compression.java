class Solution {
    public int compress(char[] chars) {
        int i=0;
        int index=0;
        while(i<chars.length){
        int count=0;
        char ch=chars[i];
        while(i<chars.length && ch==chars[i]){
            count++;
            i++;
        }
        
        chars[index]=ch;
        index++;
        if(count>1){
        for(char c:String.valueOf(count).toCharArray()){
            chars[index++]=c;
        }
        }
        }
        return index;
    }
}