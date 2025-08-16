package practice;

import java.util.HashMap;
import java.util.Map;

public class MinimumWindowSubstring {
	
	public static String minimumWindowSubString(String s, String t) {
		
		Map<Character,Integer> map = new HashMap<>();
		int start = 0;
		int end = 0;
		int minLen = Integer.MAX_VALUE;
		int startIndex = 0;
		
		// Create a map of key value pair of t string
		for(Character ch: t.toCharArray()) {
			map.put(ch, map.getOrDefault(ch, 0)+1);
		}
		
		int counter = map.size();
		
		while(end < s.length()) {
			Character ch = s.charAt(end);
			if(map.containsKey(ch)) {
				int count = map.get(ch);
				count--;
				map.put(ch, count);
				
				if(map.get(ch) == 0) {
					counter--;
				}
			}
			
			
			while(counter == 0) {
				minLen = Math.min(minLen, end-start+1);
				startIndex = start;
				
				Character startCh = s.charAt(start);
				if(map.containsKey(startCh)) {
					int count = map.get(startCh);
					count++;
					map.put(startCh, count);
					
					if(map.get(startCh) > 0) {
						counter++;
					}
				}
				start++; 
						
			}
			end++;
		}
		
		return minLen == Integer.MAX_VALUE?"":s.substring(startIndex, minLen+startIndex);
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
