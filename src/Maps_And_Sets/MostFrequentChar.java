package Maps_And_Sets;

import java.util.HashMap;

public class MostFrequentChar {
    static void main() {

    }
    public static char getMaxOccuringChar(String s) {
        HashMap<Character, Integer> map = new HashMap<>();
        for(int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if(map.containsKey(c)){
                int freq = map.get(c);
                map.put(c, freq + 1); // overwrite
            }
            else {
                map.put(c, 1);
            }
        }
        int maxFreq = 1;
        for(char c : map.keySet()) {
            int freq = map.get(c);
            if(freq > maxFreq) maxFreq = freq;
        }
        char ch = s.charAt(0);
        for(char c : map.keySet()) {
            int freq = map.get(c);
            if(freq == maxFreq && c<ch){
                ch = c; break;
            }
        }
        return ch;
    }
    int countPairs(int[] arr, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int ele : arr){
            map.put(ele, map.getOrDefault(ele, 0) + 1);
        }
        int pairs = 0;
        for(int ele : map.keySet()) {
            int rem1 = ele-k;
            int rem2 = ele+k;
            if(map.containsKey(rem1)) pairs += (map.get(ele))*(map.get(rem1));
            if(map.containsKey(rem2)) pairs += (map.get(ele))*(map.get(rem2));
        }
        return pairs/2;
    }
}
