import java.util.ArrayList;
import java.util.List;

class Solution {
    public long findPermutationDifference(String s, String t) {
        List<Integer>[] posS = new ArrayList[26];
        List<Integer>[] posT = new ArrayList[26];
        for (int c = 0; c < 26; c++) {
            posS[c] = new ArrayList<>();
            posT[c] = new ArrayList<>();
        }
        for (int i = 0; i < s.length(); i++) posS[s.charAt(i) - 'a'].add(i);
        for (int i = 0; i < t.length(); i++) posT[t.charAt(i) - 'a'].add(i);

        long ans = 0;
        for (int c = 0; c < 26; c++) {
            // Pair the k-th occurrence in s with the k-th in t:
            // for points on a line this order-preserving matching
            // minimises the sum of absolute differences.
            for (int k = 0; k < posS[c].size(); k++) {
                ans += Math.abs(posS[c].get(k) - posT[c].get(k));
            }
        }
        return ans;
    }
}
