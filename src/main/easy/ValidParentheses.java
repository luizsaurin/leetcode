package main.easy;

import java.util.ArrayDeque;
import java.util.Deque;

import test.TestRunner;

/**
 * @see https://leetcode.com/problems/valid-parentheses/
 */
public class ValidParentheses {

	public boolean isValid(String s) {

		Deque<Character> stack = new ArrayDeque<>();

		if (s == null || s.isBlank()) return false;

		for (int i = 0; i < s.length(); i++) {
			char current = s.charAt(i);

			if (stack.isEmpty() || isOpen[current]) {
				stack.push(current);
				continue;
			}

			if (current != pair[stack.peek()]) {
				return false;
			}

			stack.pop();
		}

		return stack.isEmpty();
	}

	private static final boolean[] isOpen = new boolean[128];

	static {
		isOpen['('] = true;
		isOpen['{'] = true;
		isOpen['['] = true;
		isOpen[')'] = false;
		isOpen['}'] = false;
		isOpen[']'] = false;
	}

	private static final char[] pair = new char[128];

	static {
		pair['('] = ')';
		pair['{'] = '}';
		pair['['] = ']';
	}

	@SuppressWarnings("java:S1172")
	public static void main(String[] args) {

		ValidParentheses solution = new ValidParentheses();

		String name = ValidParentheses.class.getSimpleName();

		TestRunner.run(name, "()", true, solution.isValid("()"));
		TestRunner.run(name, "()[]{}", true, solution.isValid("()[]{}"));
		TestRunner.run(name, "(]", false, solution.isValid("(]"));
		TestRunner.run(name, "([])", true, solution.isValid("([])"));
		TestRunner.run(name, "([)]", false, solution.isValid("([)]"));
		TestRunner.run(name, "(", false, solution.isValid("("));
		TestRunner.run(name, "(((", false, solution.isValid("((("));
		TestRunner.run(name, "(()", false, solution.isValid("(()"));
		TestRunner.run(name, "{{[", false, solution.isValid("{{["));
	}

}
