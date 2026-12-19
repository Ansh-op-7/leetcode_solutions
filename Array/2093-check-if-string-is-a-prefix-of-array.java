class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String ansh = "";

        for (int i = 0; i < words.length; i++) {
            ansh += words[i];

            if (ansh.equals(s)) {
                return true;
            }

            if (ansh.length() > s.length()) {
                return false;
            }
        }

        return false;
    }
}
