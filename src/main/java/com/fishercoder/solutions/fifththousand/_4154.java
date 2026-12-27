package com.fishercoder.solutions.fifththousand;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class _4154 {
    public static class Solution1 {

        public long findPermutationDifference(String s, String t) {
            long ans = 0;
            Map<Integer, List<Integer>> sMap = getIndices(s);
            Map<Integer, List<Integer>> tMap = getIndices(t);
            for (Map.Entry<Integer, List<Integer>> entry : sMap.entrySet()) {
                Integer index = entry.getKey();
                List<Integer> sList = entry.getValue();
                List<Integer> tList = tMap.get(index);
                for (int i = 0; i < tList.size(); i++) {
                    ans += Math.abs(tList.get(i) - sList.get(i));
                }
            }
            return ans;
        }

        private Map<Integer, List<Integer>> getIndices(String str) {
            Map<Integer, List<Integer>> map = new HashMap<>();
            for (int i = 0; i < str.length(); i++) {
                int index = str.charAt(i) - 'a';
                List<Integer> list = map.getOrDefault(index, new ArrayList<>());
                list.add(i);
                map.put(index, list);
            }
            return map;
        }
    }
}
