package variableSizedSlidingWindow;

import java.util.HashMap;
import java.util.Map;

public class MinimumWindowSubstring {

	public static String minimumWindowSubString(String s, String t) {

		Map<Character, Integer> map = new HashMap<>();
		int start = 0;
		int end = 0;
		int minLen = Integer.MAX_VALUE;
		int startIndex = 0;

		for (Character ch : t.toCharArray()) {
			map.put(ch, map.getOrDefault(ch, 0) + 1);
		}

		int counter = map.size();

		while (end < s.length()) {
			Character ch = s.charAt(end);
			if (map.containsKey(ch)) {
				int count = map.get(ch);
				count--;
				map.put(ch, count);

				if (map.get(ch) == 0) {
					counter--;
				}
			}

			while (counter == 0) {
				Character startChar = s.charAt(start);
				int winSize = end - start + 1;
				if (minLen > winSize) {
					minLen = winSize;
					startIndex = start;
				}

				if (map.containsKey(startChar)) {
					int count = map.get(startChar);
					count++;
					map.put(startChar, count);

					if (map.get(startChar) > 0) {
						counter++;
					}
				}
				start++; // shrink the window
			}
			end++;
		}
		return minLen == Integer.MAX_VALUE ? "" : s.substring(startIndex, minLen + startIndex);

	}

	public static void main(String[] args) {
		String s = "ADOBECODEBANC";
        String t = "ABC";
        System.out.println(minimumWindowSubString(s, t)); // Output: "BANC"
        
        s = "a";
        t = "a";
        System.out.println(minimumWindowSubString(s, t)); // Output: "a"
        
        s = "a";
        t = "aa";
        System.out.println(minimumWindowSubString(s, t)); // Output: ""
	}

}
