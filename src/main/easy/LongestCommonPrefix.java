package main.easy;

import test.TestRunner;

/**
 * @see https://leetcode.com/problems/longest-common-prefix/
 */
public class LongestCommonPrefix {

	public String longestCommonPrefix(String[] strs) {

		String result = strs[0];
		boolean foundMatches = false;

		for (int i = 1; i < strs.length; i++) {

			String current = strs[i];
			int seen = 0;

			for (int j = 0; j < current.length(); j++) {
				if (result.charAt(j) == current.charAt(j)) {
					seen++;
					foundMatches = true;
				} else {
					break;
				}
			}

			if (seen == 0) {
				result = current;
			} else if (seen < result.length()) {
				result = result.substring(0, seen);
			}
		}

		if (!foundMatches) return "";

		return result;
	}

	@SuppressWarnings("java:S1172")
	public static void main(String[] args) {

		LongestCommonPrefix solution = new LongestCommonPrefix();

		String name = LongestCommonPrefix.class.getSimpleName();

		TestRunner.run(name, new String[] { "flower", "flow", "flight" }, "fl",
				() -> solution.longestCommonPrefix(new String[] { "flower", "flow", "flight" }));
		
		TestRunner.run(name, new String[] {"dog","racecar","car"}, "",
				() -> solution.longestCommonPrefix(new String[] {"dog","racecar","car"}));

		TestRunner.printSummary();
	}
}
