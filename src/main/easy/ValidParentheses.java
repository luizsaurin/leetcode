package main.easy;

import test.TestRunner;

/**
 * @see https://leetcode.com/problems/valid-parentheses/
 */
public class ValidParentheses {

	public boolean isValid(String s) {
        return true;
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
	}
	
}
