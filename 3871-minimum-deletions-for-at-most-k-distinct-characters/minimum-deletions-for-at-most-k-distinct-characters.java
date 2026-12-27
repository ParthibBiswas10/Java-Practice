class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character,Integer>map=new HashMap<>();
        char[] arr=s.toCharArray();

        for(char c:arr){
            map.put(c,map.getOrDefault(c,0)+1);
        }

        int d=map.size()-k;
        ArrayList<Map.Entry<Character,Integer>> list=new ArrayList<>(map.entrySet());
        list.sort(Map.Entry.comparingByValue());

        if (d <= 0) return 0;

        int deletions = 0;
        for (int i = 0; i < d; i++) {
            deletions += list.get(i).getValue();
        }
        return deletions;
    }
}