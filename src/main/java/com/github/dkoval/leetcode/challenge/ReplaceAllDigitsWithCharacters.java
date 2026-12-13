package com.github.dkoval.leetcode.challenge;

/**
 * <a href="https://leetcode.com/problems/replace-all-digits-with-characters/">Replace All Digits with Characters</a>
 * <p>
 * You are given a 0-indexed string s that has lowercase English letters in its even indices and digits in its odd indices.
 * <p>
 * You must perform an operation shift(c, x), where c is a character and x is a digit, that returns the xth character after c.
 * <p>
 * For example, shift('a', 5) = 'f' and shift('x', 0) = 'x'.
 * <p>
 * For every odd index i, you want to replace the digit s[i] with the result of the shift(s[i-1], s[i]) operation.
 * <p>
 * Return s after replacing all digits. It is guaranteed that shift(s[i-1], s[i]) will never exceed 'z'.
 * <p>
 * Note that shift(c, x) is not a preloaded function, but an operation to be implemented as part of the solution.
 * <p>
 * Constraints:
 * <ul>
 *  <li>1 <= s.length <= 100</li>
 *  <li>s consists only of lowercase English letters and digits.</li>
 *  <li>shift(s[i-1], s[i]) <= 'z' for all odd indices i.</li>
 * </ul>
 */
public interface ReplaceAllDigitsWithCharacters {

    String replaceDigits(String s);

    class ReplaceAllDigitsWithCharactersRev1 implements ReplaceAllDigitsWithCharacters {

        @Override
        public String replaceDigits(String s) {
            final var n = s.length();

            final var sb = new StringBuilder();
            for (var i = 0; i < n; i++) {
                final var c = (i % 2 == 0)
                        ? s.charAt(i)
                        : shift(s.charAt(i - 1), s.charAt(i) - '0');
                sb.append(c);
            }
            return sb.toString();
        }

        private char shift(char c, int offset) {
            return (char) (c + offset);
        }
    }
}
