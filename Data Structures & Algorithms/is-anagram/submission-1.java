class Solution {
    public boolean isAnagram(String s, String t) {


        if(s.length()!=t.length()) return false;

        HashMap<Character,Integer> track1 = new HashMap<>();


        for(char ch:s.toCharArray()){
            track1.put(ch,track1.getOrDefault(ch,0)+1);
        }
        HashMap<Character,Integer> track2 = new HashMap<>();

        for(char ch:t.toCharArray()){
            track2.put(ch,track2.getOrDefault(ch,0)+1);

        }
        
        return track1.equals(track2);
    }
}
