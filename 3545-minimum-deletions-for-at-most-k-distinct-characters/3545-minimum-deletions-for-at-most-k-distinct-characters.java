class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character, Integer> map = new HashMap<>();
        for(char ch : s.toCharArray()){
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }
        // if(map.size() <= k) return 0;

        List<Integer> freq = new ArrayList<>(map.values());

         // Sort frequencies in ascending order
        Collections.sort(freq);

        int deletion = 0;
        int remove = map.size() - k;

        for(int i = 0; i < remove ; i++){
            deletion += freq.get(i);
        }

        return deletion;

    }
}