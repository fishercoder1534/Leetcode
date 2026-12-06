package com.fishercoder.solutions.fifththousand;

public class _4131 {
    public static class Solution1 {
        public String decryptMessage(String s) {
            String[] words = s.split(" ");
            StringBuilder sb = new StringBuilder();
            StringBuilder wordSb = new StringBuilder();
            for (String word : words) {
                wordSb.setLength(0);
                String[] secretAndKey = word.split("#");
                String secret = secretAndKey[0];
                int shift = Integer.parseInt(secretAndKey[1]) % 26;
                for (char c : secret.toCharArray()) {
                    wordSb.append((char) ((c - 'a' - shift + 26) % 26 + 'a'));
                }
                sb.append(wordSb);
                sb.append(" ");
            }
            sb.deleteCharAt(sb.length() - 1);
            return sb.toString();
        }
    }
}
