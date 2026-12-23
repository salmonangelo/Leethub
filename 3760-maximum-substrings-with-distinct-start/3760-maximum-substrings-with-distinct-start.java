import java.util.*;
class Solution {
    public int maxDistinct(String s) {
        HashSet<Character> ans = new HashSet<>();
        for(char c : s.toCharArray()){
            ans.add(c);
        }
        return ans.size();
    }
}