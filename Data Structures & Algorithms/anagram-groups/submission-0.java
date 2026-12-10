class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        

        HashMap<String,List<String>> trackAnagram = new HashMap<>();

        List<List<String>> resultList = new ArrayList<>();

        for(int i=0; i<strs.length;i++){

            char[] chars= strs[i].toCharArray();
            Arrays.sort(chars);
            String sorted = new String(chars);

            trackAnagram.computeIfAbsent(sorted,k -> new ArrayList<>()).add(strs[i]);
            }

        return new ArrayList<>(trackAnagram.values());
    }
}
