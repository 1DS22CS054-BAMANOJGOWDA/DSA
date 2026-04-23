public int lengthOfLongestSubstring(String s) {
    Set<Character> set = new HashSet<>();
    int left = 0;
    int maxLen = 0;

    for (int right = 0; right < s.length(); right++) {
        // shrink window while duplicate exists
        while (set.contains(s.charAt(right))) {
            set.remove(s.charAt(left));
            left++;
        }
        // add new character to window
        set.add(s.charAt(right));

        // update maxLen
        maxLen = Math.max(maxLen, right - left + 1);
    }
    return maxLen;
}

/*
Complexity
TimeO(n) — each character visited at most twice (right and left pointers)
SpaceO(min(m, n)) — set size up to number of unique chars or string length
Pattern Card — Sliding Window (Updated)
Trigger: "longest substring without repeating characters", "unique characters", "maximum length of substring"

*/
