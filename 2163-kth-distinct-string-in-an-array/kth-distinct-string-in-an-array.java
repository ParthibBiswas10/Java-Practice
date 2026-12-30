class Solution {
    public String kthDistinct(String[] arr, int k) {
        int n=arr.length;
        if(n<k)return "";
        LinkedHashMap<String,Integer> map=new LinkedHashMap<>();
        for(String s:arr){
            map.put(s,map.getOrDefault(s,0)+1);

        }
        /*ArrayList<String> list=new ArrayList<>();

        for(String key:map.keySet()){
            if(map.get(key)==1) list.add(key);
        }
        if(list.size()<k) return "";
        else return list.get(k-1);*/

        for(String s:arr){
            if(map.get(s)==1){
                k--;
                if(k==0) return s;
            }
        }
        return "";
    }
}