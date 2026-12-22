import java.util.Arrays;

class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int n1 = s1.length(), n2 = s2.length();
        if (n1 > n2) return false;

        int[] s1Count = new int[26];
        int[] windowCount = new int[26];

        for (int i = 0; i < n1; i++) {
            s1Count[s1.charAt(i) - 'a']++;
            windowCount[s2.charAt(i) - 'a']++;
        }

        for (int i = n1; i < n2; i++) {
            if (Arrays.equals(s1Count, windowCount)) {
                return true;
            }
            windowCount[s2.charAt(i) - 'a']++;
            windowCount[s2.charAt(i - n1) - 'a']--;
        }

        return Arrays.equals(s1Count, windowCount);
    }
}
