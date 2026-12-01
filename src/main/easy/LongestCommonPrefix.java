package main.easy;

import test.TestRunner;

/**
 * @see https://leetcode.com/problems/longest-common-prefix/
 */
public class LongestCommonPrefix {

	public String longestCommonPrefix(String[] strs) {

		StringBuilder sb = new StringBuilder();

		int idx = 0;

		while (idx < strs[0].length()) {
			
			char current = strs[0].charAt(idx);
			
			for (int i = 1; i < strs.length; i++) {
	
				String word = strs[i];
	
				if (idx >= word.length() || word.charAt(idx) != current) {
					return sb.toString();
				}
			}

			sb.append(current);
			idx++;
		}

		return sb.toString();
	}

	@SuppressWarnings({"java:S1172", "java:S1192"})
	public static void main(String[] args) {

		LongestCommonPrefix solution = new LongestCommonPrefix();

		String name = LongestCommonPrefix.class.getSimpleName();

		TestRunner.run(name, new String[] { "flower", "flow", "flight" }, "fl", solution.longestCommonPrefix(new String[] { "flower", "flow", "flight" }));

		TestRunner.run(name, new String[] { "flow", "flower" }, "flow", solution.longestCommonPrefix(new String[] { "flow", "flower" }));

		TestRunner.run(name, new String[] { "dog", "racecar", "car" }, "", solution.longestCommonPrefix(new String[] { "dog", "racecar", "car" }));
	}
}
